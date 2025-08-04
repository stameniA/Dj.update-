 package com.example.djUpdate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.compose.AppTheme
import com.example.djUpdate.data.Tip
import com.example.djUpdate.data.TipsData.tipList


 class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { DjTopAppBar() }
                    ) { innerPadding ->
                    LazyColumn(contentPadding = innerPadding) {
                        items(tipList) {item ->
                            Tips(item, Modifier.fillMaxSize())
                        }
                    }
                }
            }
        }
    }
}



 @OptIn(ExperimentalMaterial3Api::class)
 @Composable
 fun DjTopAppBar(modifier: Modifier = Modifier) {
     CenterAlignedTopAppBar(
         title = {
             Row(
                 verticalAlignment = Alignment.CenterVertically,
                 modifier = Modifier.fillMaxWidth(),
                 horizontalArrangement = Arrangement.Center
             ) {
                 Image(
                     painter = painterResource(R.drawable.dj_logo),
                     contentDescription = null,
                     contentScale = ContentScale.Crop,
                     modifier = Modifier.size(34.dp)
                 )
                 Spacer(modifier = Modifier.size(15.dp))
                 Text(
                     text = stringResource(R.string.app_name),
                     style = MaterialTheme.typography.displaySmall.copy(
                         fontWeight = FontWeight.Bold
                     )
                 )
             }
         },
         modifier = modifier,

     )
 }

 @Composable
 fun PreviewList() {
     Scaffold(
         modifier = Modifier.fillMaxSize(),
         topBar = { DjTopAppBar() }
     ) { innerPadding ->
         LazyColumn(contentPadding = innerPadding) {
             items(tipList) {item ->
                 Tips(item, Modifier.fillMaxSize())
             }
         }
     }
 }

 @Composable
 private fun MoreButton(
     expanded: Boolean,
     onClick: () -> Unit,
     modifier: Modifier = Modifier
 ) {
     IconButton(
         onClick = onClick,
         modifier = modifier
     ) {
         Icon(
             imageVector = if(expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
             contentDescription = stringResource(R.string.expand_more_button),
             tint = MaterialTheme.colorScheme.onSecondary
         )
     }
 }


 @Composable
fun Tips(tip: Tip, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
     Card(
         shape = MaterialTheme.shapes.large,
         colors = CardDefaults.cardColors(MaterialTheme.colorScheme.primary),
         modifier = modifier.padding(16.dp)
             .animateContentSize(
                 animationSpec = spring(
                     stiffness = Spring.StiffnessMedium,
                     dampingRatio = Spring.DampingRatioNoBouncy
                 )
             )
     ) {
         Column(modifier = Modifier
             .padding(10.dp)
         ) {
             Text(text = stringResource(tip.day),
                 style = MaterialTheme.typography.labelLarge
             )
             Text(text = stringResource(tip.title),
                 style = MaterialTheme.typography.headlineMedium
             )
             Image(
                 painter = painterResource(tip.image),
                 contentDescription = null,
                 modifier = Modifier
                     .height(200.dp)
                     .fillMaxWidth()
                     .padding(top = 10.dp, bottom = 10.dp),
                 contentScale = ContentScale.Crop
             )
             MoreButton(
                 expanded = expanded,
                 onClick = { expanded = !expanded }
             )
             if(expanded) {
                 Text(
                     text = stringResource(tip.description),
                     modifier = Modifier.padding(bottom = 10.dp)
                 )
             }
         }
     }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppTheme {
        PreviewList()
    }
}