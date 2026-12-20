package com.example.binxlearn

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Black = Color(0xFF050505)
val CardBg = Color(0xFF14100A)
val Gold = Color(0xFFD4A017)
val LightGold = Color(0xFFFFE9B0)
val Cream = Color(0xFFFFF6DE)
val Grey = Color(0xFFCFC4A5)

data class Item(val icon:String,val title:String,val sub:String,val steps:List<String>)

val money = listOf(
Item("📦","Dropshipping","Sell products online without holding stock.",listOf("Looking for best product on TikTok","Find supplier on AliExpress","Make WhatsApp / TikTok shop page","Post product video","Customer pays","Supplier sends product","Keep profit")),
Item("🎵","TikTok Money","Earn from views, creators & live gifts.",listOf("Pick one niche","Post daily videos","Hook in first 3 seconds","Go live","Grow followers","Earn gifts and deals")),
Item("🔗","Affiliate Marketing","Promote products and earn commission.",listOf("Pick a product","Get your link","Make helpful content","Share link","Track sales","Get commission")),
Item("💻","Freelancing","Get paid for skills like design & writing.",listOf("Pick one skill","Make samples","Create profile","Apply daily","Deliver good work","Get paid and reviews")),
Item("▶️","YouTube Money","Grow a channel and earn from ads.",listOf("Pick niche","Plan videos","Film and edit","Post weekly","Grow watch time","Monetize channel")),
Item("📚","Selling Notes Online","Turn your notes into income.",listOf("Make clean notes","Make PDF","Post samples","Sell on WhatsApp","Deliver PDF","Keep profit")),
Item("💬","WhatsApp Selling","Sell products directly in chats.",listOf("Pick product","Post status daily","Reply fast","Take orders","Deliver","Ask for referrals")),
Item("📘","Facebook Page Money","Grow a page and earn from views.",listOf("Create page","Pick niche","Post reels daily","Reply comments","Grow followers","Monetize")),
Item("🎨","Graphic Design","Create designs clients pay for.",listOf("Learn Canva","Make samples","Post designs","Find clients","Deliver fast","Get paid")),
Item("🎬","Video Editing","Edit videos for brands & creators.",listOf("Learn CapCut","Edit samples","Post before/after","Find creators","Deliver videos","Charge per video")),
Item("🤖","AI Services","Use AI tools to work faster & earn.",listOf("Learn AI tools","Pick service","Make samples","Find clients","Deliver fast","Get paid")),
Item("👩‍🏫","Online Tutoring","Teach subjects and get paid online.",listOf("Pick subject","Make lesson plan","Post offer","Teach on Zoom/WhatsApp","Give homework","Get paid"))
)
val trading = listOf(
Item("🕯️","Candles","Understand candlestick patterns and what they signal.",listOf("Green candle = buyers win","Red candle = sellers win","Body shows open to close","Wick shows rejection","Big candle = strong move")),
Item("📈","Reading the Trend","Spot direction, momentum and key market moves.",listOf("Higher highs = uptrend","Lower lows = downtrend","Sideways = no trend","Trade with trend","Wait for confirmation")),
Item("🎯","Strategies","Simple plans for entries, exits and consistency.",listOf("Breakout Strategy","Mark resistance","Wait strong close above","Enter on retest","Stop loss below line","Take profit 1:2")),
Item("🛡️","Risk Management","Protect your capital and control every trade.",listOf("Risk 1% per trade","Always use stop loss","No revenge trading","Journal every trade","Protect capital first")),
Item("🚪","Entries and Exits","Know when to get in, when to take profit.",listOf("Wait for setup","Enter with plan","Set stop loss","Set take profit","Exit without fear")),
Item("🧱","Support and Resistance","Find key levels where price reacts and reverses.",listOf("Support = price bounces up","Resistance = price rejects down","Mark old highs/lows","Wait reaction","Trade the bounce or break"))
)
val education = listOf(
Item("🎓","Primary 7","Primary Leaving • PLE EXAM",listOf("Mathematics","English","Science","Social Studies","Past papers","Revision plan")),
Item("🔬","Secondary 4","UCE • UCE EXAM",listOf("Mathematics","English","Biology","Chemistry","Physics","Past papers")),
Item("📖","Secondary 6","UACE • UACE EXAM",listOf("Principal subjects","Subsidiary subjects","Essays","Past papers","Revision timetable","Exam techniques"))
)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  setContent { BinxApp() }
 }
}

@Composable
fun BinxApp() {
 var tab by remember { mutableStateOf("Home") }
 var selected by remember { mutableStateOf<Item?>(null) }
 var xp by remember { mutableStateOf(1250) }
 var done by remember { mutableStateOf<Set<String>>(emptySet()) }
 var unlocked by remember { mutableStateOf(false) }
 var screen by remember { mutableStateOf("") }
 var name by remember { mutableStateOf("Benjamin") }
 val total = (money+trading+education).sumOf { it.steps.size }
 val percent = if(total==0) 0 else done.size*100/total
 MaterialTheme {
  Surface(color = Black, modifier = Modifier.fillMaxSize()) {
   Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF1A1205), Black)))) {
    Header(xp) { screen = "Profile" }
    Box(Modifier.weight(1f)) {
     when {
      screen=="Profile" -> Profile(name,{name=it},unlocked,percent,done.size,{screen=""},{screen="Payment"})
      screen=="Payment" -> Payment({screen=""}){ unlocked=true; screen="Profile" }
      selected != null -> Detail(selected!!,done,{selected=null}){ key -> if(key !in done){ done=done+key; xp+=10 } }
      tab=="Home" -> HomeScreen(percent,{tab="Money"},{tab="Trading"},{tab="Learn"},{selected=it},{screen="Payment"})
      tab=="Money" -> ListScreen("Money Making Ways","12 proven ways. Pick one and start today. Scroll down 👇","UNLOCKED • MONEY",money){selected=it}
      tab=="Trading" -> ListScreen("Trading","Learn how markets move. Scroll down 👇","MONEY • TRADING",trading){selected=it}
      else -> ListScreen("Education","Choose your class. Scroll down 👇","SCHOOL • EDUCATION",education){selected=it}
     }
    }
    BottomBar(tab){ tab=it; selected=null; screen="" }
   }
  }
 }
}

@Composable
fun Header(xp:Int,profile:()->Unit) {
 Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
  Text("B", color=Gold, fontSize=34.sp, fontWeight=FontWeight.Bold)
  Column(Modifier.padding(start=8.dp)) {
   Text("BINX", color=Cream, fontSize=24.sp, fontFamily=FontFamily.Serif, fontWeight=FontWeight.Bold)
   Text("-learn • Offline ✓", color=Gold, fontSize=13.sp)
  }
  Spacer(Modifier.weight(1f))
  Box(Modifier.border(1.dp,Gold,RoundedCornerShape(12.dp)).padding(horizontal=12.dp,vertical=6.dp)) {
   Text("⚡ XP\n$xp", color=LightGold, fontWeight=FontWeight.Bold)
  }
  Text("  🔔  ", fontSize=20.sp)
  Box(Modifier.size(42.dp).clip(RoundedCornerShape(10.dp)).background(Gold).clickable{profile()}, contentAlignment=Alignment.Center) {
   Text("😀", fontSize=24.sp)
  }
 }
}

@Composable
fun TitleBlock(tag:String,title:String,sub:String) {
 Text("‹  $tag  🔓", color=Gold, modifier=Modifier.padding(horizontal=16.dp).border(1.dp,Gold,RoundedCornerShape(20.dp)).padding(horizontal=12.dp,vertical=5.dp))
 Text(title, color=Cream, fontSize=40.sp, fontFamily=FontFamily.Serif, fontWeight=FontWeight.Bold, modifier=Modifier.padding(horizontal=16.dp,vertical=8.dp))
 Text(sub, color=Grey, modifier=Modifier.padding(horizontal=16.dp))
 Spacer(Modifier.height(14.dp))
}

@Composable
fun GoldCard(onClick:()->Unit={},content:@Composable ColumnScope.()->Unit) {
 Column(Modifier.fillMaxWidth().padding(horizontal=16.dp,vertical=6.dp).clip(RoundedCornerShape(16.dp)).background(CardBg)
  .border(1.dp,Gold.copy(alpha=.7f),RoundedCornerShape(16.dp)).clickable{onClick()}.padding(16.dp),content=content)
}

fun picture(item:Item):String = when(item.title) {
 "Dropshipping" -> "📱 🔍 📦 ✈️ 🏠 💰"
 "TikTok Money" -> "📱 🎵 🎬 👀 🎁 💰"
 "Affiliate Marketing" -> "🔗 📱 👥 🛒 💰"
 "Freelancing" -> "💻 🎨 ✍️ 👤 💰"
 "YouTube Money" -> "▶️ 🎥 👀 📈 💰"
 "Selling Notes Online" -> "📚 ✍️ 📄 📱 💰"
 "WhatsApp Selling" -> "💬 📱 🛍️ 🚚 💰"
 "Facebook Page Money" -> "📘 🎬 👥 👀 💰"
 "Graphic Design" -> "🎨 🖼️ 📱 👤 💰"
 "Video Editing" -> "🎬 ✂️ 🎵 📱 💰"
 "AI Services" -> "🤖 💻 ⚡ 👤 💰"
 "Online Tutoring" -> "👩‍🏫 📚 💻 🎓 💰"
 "Candles" -> "🕯️ 🟩 🟥 📊 👀"
 "Reading the Trend" -> "📈 ↗️ ↘️ ➡️ 🎯"
 "Strategies" -> "🎯 🧱 💥 📈 💰"
 "Risk Management" -> "🛡️ 💰 ⚠️
