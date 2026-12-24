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

val Black = Color(0xFF2A1D05)
val CardBg = Color(0xFF3D2A08)
val Gold = Color(0xFFF5C542)
val LightGold = Color(0xFFFFE9B0)
val Cream = Color(0xFFFFF6DE)
val Grey = Color(0xFFCFC4A5)

data class Item(val icon:String,val title:String,val sub:String,val steps:List<String>)

val money = listOf(
Item("📦","Dropshipping","Dropshipping is selling a product you do not keep at home. You post photos and videos on TikTok and WhatsApp, customer pays you first, then you order from supplier and supplier sends to customer. Your profit is difference between your price and supplier price. Start with one problem product, test with small money, reply customers fast, and never lie about delivery time. Trust brings repeat buyers.",listOf("Looking for best product on TikTok","Find supplier on AliExpress","Make WhatsApp / TikTok shop page","Post product video","Customer pays","Supplier sends product","Keep profit")),
Item("🎵","TikTok Money","TikTok Money is earning from attention. Pick one topic like money tips, comedy, or school life, and post every day. First 3 seconds must hook people with a question or problem. Reply comments, go live, and learn which videos people watch to end. Money comes from live gifts, brand deals, selling your product, and sending followers to WhatsApp. One viral video can change everything, but consistency makes it happen.",listOf("Pick one niche","Post daily videos","Hook in first 3 seconds","Go live","Grow followers","Earn gifts and deals")),
Item("🔗","Affiliate Marketing","Affiliate Marketing is recommending a product and earning commission when someone buys using your link or code. You do not own the product and you do not deliver it. Choose products you trust, show real problem it solves, post review videos, and answer questions honestly. Put link in bio and WhatsApp status. Small commission from many people becomes big money. Never promote scams, your name is your business.",listOf("Pick a product","Get your link","Make helpful content","Share link","Track sales","Get commission")),
Item("💻","Freelancing","Freelancing is selling your skill to people online, like design, writing, video editing, or making logos. Pick one skill, practice daily, make samples even before clients come, then show samples on WhatsApp, TikTok, and Fiverr. Start with small price to get reviews, deliver on time, and communicate politely. Good reviews bring bigger clients. Your phone is your office, your skill is your salary.",listOf("Pick one skill","Make samples","Create profile","Apply daily","Deliver good work","Get paid and reviews")),
Item("▶️","YouTube Money","YouTube Money is building a channel people return to every week. Pick one niche like money, education, comedy, or football, and make clear title and thumbnail before filming. Teach something useful, speak with energy, and cut boring parts. Money comes from ads after monetization, brand deals, and selling your own product. Views grow slow at first, then old videos keep earning while you sleep.",listOf("Pick niche","Plan videos","Film and edit","Post weekly","Grow watch time","Monetize channel")),
Item("📚","Selling Notes Online","Selling Notes Online is turning your school notes into a PDF students pay for. Make notes clean, simple, and easy to revise, add examples and past paper answers, then post free sample page on WhatsApp status. Students pay small money, you send PDF instantly. One PDF can sell many times without printing cost. Best subjects are ones students fear before exams..",listOf("Make clean notes","Make PDF","Post samples","Sell on WhatsApp","Deliver PDF","Keep profit")),
Item("💬","WhatsApp Selling","WhatsApp Selling is using your status and chats as your shop. Post clear photos, price, and benefit every day, not only when you need money. Reply fast, be polite, confirm order, location, and payment before delivery. Ask happy customers for referrals and post their feedback. People buy from person they trust and see daily. Your status viewers are your future customers..",listOf("Pick product","Post status daily","Reply fast","Take orders","Deliver","Ask for referrals")),
Item("📘","Facebook Page Money","Facebook Page Money is growing a page with reels and posts people share. Pick one niche like comedy, money, football, or motivation, post daily, and reply comments to keep people talking. Short videos bring followers fast. Money comes from monetization, brand deals, live, and selling products to followers. Consistency and original content are key, copying videos can block earning..",listOf("Create page","Pick niche","Post reels daily","Reply comments","Grow followers","Monetize")),
Item("🎨","Graphic Design","Graphic Design is making posters, logos, flyers, and social media posts businesses pay for. Learn Canva first, copy good designs for practice, then make your own samples for shops, churches, salons, and events. Post before and after designs on status. Charge per design, ask for deposit, deliver clean file on time. Every business needs customers, good design helps them sell..",listOf("Learn Canva","Make samples","Post designs","Find clients","Deliver fast","Get paid")),
Item("🎬","Video Editing","Video Editing is turning raw clips into videos people watch to end. Learn CapCut, add captions, zoom, sound effects, and cut silence. Practice by editing your own TikToks and sample ads for businesses. Post before and after, then offer creators 3 videos trial. Charge per video or weekly package. Every creator needs editor, good editing increases views and sales..",listOf("Learn CapCut","Edit samples","Post before/after","Find creators","Deliver videos","Charge per video")),
Item("🤖","AI Services","AI Services is using AI tools to do work faster for clients, like writing captions, business ideas, CVs, assignments help, logos, and content plans. Learn how to ask AI good questions, then edit output so it sounds human and correct. Sell package to businesses and students, deliver fast, charge for result not time. AI will not replace you, person using AI will replace person refusing..",listOf("Learn AI tools","Pick service","Make samples","Find clients","Deliver fast","Get paid")),
Item("👩‍🏫","Online Tutoring","Online Tutoring is teaching subject you understand to students on WhatsApp or Zoom and getting paid. Pick one subject and class, make simple lesson plan, post free tip or short lesson to prove you can teach. Charge per lesson or per week, give homework, mark it, and encourage student. Parents pay for improvement and discipline. Start with 2 students, results bring more..",listOf("Pick subject","Make lesson plan","Post offer","Teach on Zoom/WhatsApp","Give homework","Get paid"))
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
   Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF5C4308),Color(0xFF1A1205), Black)))) {
    Header(xp) { screen = "Profile" }
    Box(Modifier.weight(1f)) {
     when {
      screen=="Profile" -> Profile(name,{name=it},unlocked,percent,done.size,{screen=""},{screen="Payment"})
      screen=="Payment" -> Payment({screen=""}){ unlocked=true; screen="Profile" }
      selected != null -> Detail(selected!!,done,{selected=null}){ key -> if(key !in done){ done=done+key; xp+=10 } }
      tab=="Home" -> HomeScreen(percent,{if(unlocked)tab="Money" else screen="Payment"},{tab="Trading"},{tab="Learn"},{selected=it},{screen="Payment"})
      tab=="Money" -> ListScreen("Money Making Ways","12 proven ways. Pick one and start today. Scroll down 👇","UNLOCKED • MONEY",money){selected=it}
      tab=="Trading" -> ListScreen("Trading","Learn how markets move. Scroll down 👇","MONEY • TRADING",trading){selected=it}
      else -> ListScreen("Education","Choose your class. Scroll down 👇","SCHOOL • EDUCATION",education){selected=it}
     }
    }
    BottomBar(tab){ if(it=="Money" && !unlocked){screen="Payment"} else {tab=it; selected=null; screen=""} }
   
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
 Text(title, color=Cream, fontSize=40.sp,lineHeight=46.sp,fontFamily=FontFamily.Serif, fontWeight=FontWeight.Bold, modifier=Modifier.padding(horizontal=16.dp,vertical=8.dp))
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
 "Risk Management" -> "🛡️ 💰 ⚠️"
  "Entries and Exits" -> "🚪 📈 🎯 🚪 💰"
 "Support and Resistance" -> "🧱 📉 ⬆️ 📈 ⬇️"
 "Primary 7" -> "🎓 📚 ✏️ 📝 🏆"
 "Secondary 4" -> "🔬 📚 🧪 📝 🏆"
 else -> "📖 🎓 📝 🏆 🌟"
}

@Composable
fun HomeScreen(percent:Int,moneyGo:()->Unit,tradingGo:()->Unit,learnGo:()->Unit,open:(Item)->Unit,payment:()->Unit) {
 var query by remember{mutableStateOf("")}
 val results = if(query.isBlank()) emptyList() else (money+trading+education).filter{it.title.contains(query,true)||it.sub.contains(query,true)}
 LazyColumn {
  item{ TitleBlock("BINX • LEARN","Learn. Earn.\nGrow.","Real money skills and school, step by step. Scroll down 👇 Works offline.") }
  item{ OutlinedTextField(query,{query=it},label={Text("🔍 Search lessons")},modifier=Modifier.fillMaxWidth().padding(horizontal=16.dp),colors=OutlinedTextFieldDefaults.colors(focusedTextColor=Cream,unfocusedTextColor=Cream,focusedBorderColor=Gold,unfocusedBorderColor=Gold)) }
  itemsIndexed(results){_,item-> GoldCard(onClick={open(item)}){ Text(item.icon+"  "+item.title,color=Cream,fontSize=20.sp,fontWeight=FontWeight.Bold) } }
  item{
   Row(Modifier.horizontalScroll(rememberScrollState()).padding(16.dp)) {
    listOf("💰 Money" to moneyGo,"📈 Trading" to tradingGo,"🎓 School" to learnGo,"🔓 Unlock" to payment).forEach{(label,go)->
     Text(label,color=LightGold,modifier=Modifier.padding(end=8.dp).border(1.dp,Gold,RoundedCornerShape(20.dp)).clickable{go()}.padding(horizontal=14.dp,vertical=8.dp))
    }
   }
   GoldCard{
    Text("Your Progress  $percent%",color=Cream,fontSize=20.sp,fontWeight=FontWeight.Bold)
    LinearProgressIndicator(progress={percent/100f},color=Gold,trackColor=Color.DarkGray,modifier=Modifier.fillMaxWidth().padding(top=10.dp))
   }
  }
  item{ GoldCard(onClick=moneyGo){
   Text("💰  Money Making Ways",color=Cream,fontSize=24.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Bold)
   Text("📦 🎵 🔗 💻 ▶️ 📚\nDropshipping, TikTok, freelancing and 9 more ways.",color=Grey)
   Text("START →",color=Gold,fontWeight=FontWeight.Bold,modifier=Modifier.padding(top=10.dp))
  }}
  item{ GoldCard(onClick=tradingGo){
   Text("📈  Trading",color=Cream,fontSize=24.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Bold)
   Text("🕯️ 📈 🎯 🛡️ 🧱\nCandles, trend, strategies and risk.",color=Grey)
  }}
  item{ GoldCard(onClick=learnGo){
   Text("🎓  Education P7 - S6",color=Cream,fontSize=24.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Bold)
   Text("🎓 🔬 📖\nPLE, UCE and UACE exam preparation.",color=Grey)
  }}
  item{ About() }
 }
}

@Composable
fun ListScreen(title:String,sub:String,tag:String,items:List<Item>,open:(Item)->Unit) {
 var query by remember{mutableStateOf("")}
 val shown = items.filter{it.title.contains(query,true)||it.sub.contains(query,true)}
 LazyColumn {
  item{ TitleBlock(tag,title,sub) }
  item{ OutlinedTextField(query,{query=it},label={Text("🔍 Search")},modifier=Modifier.fillMaxWidth().padding(horizontal=16.dp,vertical=6.dp),colors=OutlinedTextFieldDefaults.colors(focusedTextColor=Cream,unfocusedTextColor=Cream,focusedBorderColor=Gold,unfocusedBorderColor=Gold)) }
  itemsIndexed(shown){index,item->
   GoldCard(onClick={open(item)}){
    Text(picture(item),fontSize=22.sp,textAlign=TextAlign.Center,modifier=Modifier.fillMaxWidth().padding(bottom=10.dp))
    Row(verticalAlignment=Alignment.CenterVertically){
     Text(item.icon,fontSize=34.sp)
     Column(Modifier.weight(1f).padding(horizontal=12.dp)){
      Text(item.title,color=Cream,fontSize=22.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Bold)
      Text(item.sub,color=Grey,fontSize=14.sp)
      if(index==0) Text("START →",color=Gold,fontWeight=FontWeight.Bold)
     }
     Text("🔓  ›",color=Gold,fontSize=20.sp)
    }
   }
  }
  item{ About() }
 }
}
@Composable
fun Detail(item:Item,done:Set<String>,onBack:()->Unit,onDone:(String)->Unit) {
 var openStep by remember(item.title){mutableStateOf(0)}
 var answer by remember(item.title){mutableStateOf("")}
 val finished = item.steps.count{"${item.title}-$it" in done}
 val percent = finished*100/item.steps.size
 LazyColumn {
  item{
   Text("‹ Back",color=Gold,modifier=Modifier.padding(16.dp).clickable{onBack()})
   TitleBlock("BINX • ${item.title.uppercase()}",item.title,item.sub+" Scroll down 👇 Tap each step.")
   GoldCard{
    Text(picture(item),fontSize=36.sp,textAlign=TextAlign.Center,modifier=Modifier.fillMaxWidth().padding(vertical=14.dp))
    Text("👆 This picture shows the journey, left to right, until money / success.",color=Grey,textAlign=TextAlign.Center,modifier=Modifier.fillMaxWidth())
    Spacer(Modifier.height(12.dp))
    Text(item.icon+"  START →",color=LightGold,fontSize=26.sp,fontWeight=FontWeight.Bold)
    Text("${item.steps.size} Steps • $finished done • $percent%",color=Grey)
    LinearProgressIndicator(progress={percent/100f},color=Gold,trackColor=Color.DarkGray,modifier=Modifier.fillMaxWidth().padding(top=10.dp))
   }
   GoldCard{
    Text("🤔 What is ${item.title}?",color=LightGold,fontSize=22.sp,fontWeight=FontWeight.Bold)
    Text(whatIs(item),color=Cream,modifier=Modifier.padding(top=8.dp),lineHeight=24.sp)
   }
  }
  itemsIndexed(item.steps){index,step->
   val key="${item.title}-$step"
   Column(horizontalAlignment=Alignment.CenterHorizontally){
    GoldCard(onClick={openStep=index}){
     Row(verticalAlignment=Alignment.CenterVertically){
      Box(Modifier.size(36.dp).clip(CircleShape).background(if(key in done)Gold else Color.Transparent).border(1.dp,Gold,CircleShape),contentAlignment=Alignment.Center){
       Text(if(key in done)"✓" else "${index+1}",color=if(key in done)Black else LightGold,fontWeight=FontWeight.Bold)
      }
      Text(step,color=Cream,fontSize=19.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Bold,modifier=Modifier.weight(1f).padding(horizontal=12.dp))
      Text(if(openStep==index)"⌃" else "›",color=Gold,fontSize=24.sp)
     }
     if(openStep==index){
      Spacer(Modifier.height(14.dp))
      Text("1️⃣ What is this step?",color=LightGold,fontSize=20.sp,fontWeight=FontWeight.Bold)
      Text("This means: $step. Do not rush. Finish this one before next step.",color=Cream,modifier=Modifier.padding(top=6.dp),lineHeight=23.sp)
      Spacer(Modifier.height(12.dp))
      Text("2️⃣ How to do it, slowly",color=LightGold,fontSize=20.sp,fontWeight=FontWeight.Bold)
      howTo(item.title,step).forEachIndexed{i,line->
       Text("${i+1}. $line",color=Grey,modifier=Modifier.padding(top=7.dp),lineHeight=23.sp)
      }
      Spacer(Modifier.height(12.dp))
      Text("3️⃣ Example",color=LightGold,fontSize=20.sp,fontWeight=FontWeight.Bold)
      Text(example(item,step),color=Cream,modifier=Modifier.padding(top=6.dp),lineHeight=23.sp)
      Spacer(Modifier.height(12.dp))
      Text("❌ Mistake to avoid",color=Color(0xFFFF9A8A),fontSize=20.sp,fontWeight=FontWeight.Bold)
      Text("Do not skip this step, do not spend big money first, and do not copy people blindly. Test small first.",color=Grey,modifier=Modifier.padding(top=6.dp),lineHeight=23.sp)
      Text("🎯 Tip: Do this step today for 30 minutes, do not just read it.",color=Gold,modifier=Modifier.padding(top=12.dp))
      Button(onClick={onDone(key)},colors=ButtonDefaults.buttonColors(containerColor=Gold),modifier=Modifier.padding(top=12.dp)){
       Text(if(key in done)"Done ✓" else "Tick Done +10 XP",color=Black,fontWeight=FontWeight.Bold)
      }
     }
    }
    if(index<item.steps.lastIndex) Text("↓",color=Gold,fontSize=22.sp)
   }
  }
  item{
   GoldCard{
    Text("🧠 Quick Quiz",color=LightGold,fontSize=22.sp,fontWeight=FontWeight.Bold)
    Text("What is the best first move in ${item.title}?",color=Cream,modifier=Modifier.padding(vertical=8.dp))
    listOf("Start small and practice","Wait forever","Spend all money first").forEach{option->
     Text((if(answer==option)"● " else "○ ")+option,color=if(answer==option)Gold else Grey,modifier=Modifier.fillMaxWidth().clickable{answer=option}.padding(vertical=8.dp))
    }
    if(answer.isNotEmpty()) Text(if(answer.startsWith("Start"))"✅ Correct!" else "❌ Try again: start small.",color=LightGold)
   }
   About()
  }
 }
}

fun whatIs(item:Item):String =
 "${item.sub} In simple words, you learn it step by step below. Scroll down 👇, tap Step 1, read slowly, do it, tick Done, then go Step 2. No need to know everything today."

fun example(item:Item,step:String):String = when {
 step.contains("best product") -> "Example: You see a mini blender video, 500k views, comments: 'price?' 'where to buy?' That is a good product sign."
 step.contains("supplier") -> "Example: Same blender on AliExpress is UGX 25,000. You sell at UGX 45,000. Difference is your profit before delivery."
 step.contains("resistance",true) -> "Example: Price touched 100 three times and fell. Later strong candle closes at 105 above line. That is breakout."
 item.title.contains("Primary")||item.title.contains("Secondary") -> "Example: Read topic 25 minutes, close book, write what you remember, then do 5 past paper questions."
 else -> "Example: A beginner in Uganda starts with phone only, does '$step' today small, posts result, improves tomorrow. Small daily work beats waiting."
}

fun howTo(topic:String,step:String):List<String>{
 if(step.contains("best product")) return listOf("Open TikTok on your phone","Search #tiktokmademebuyit","Watch videos with many views","Read comments, people asking price = they want to buy","Save 5 products","Pick 1 small, light product that solves a problem")
 if(step.contains("supplier")) return listOf("Open AliExpress app or website","Search the product name","Choose supplier with many orders and 4.5+ stars","Check price and shipping time to Uganda","Message supplier: 'Is this available?'","Do not pay big money before first customer")
 if(step.contains("resistance",true)) return listOf("Open chart","Find price level where price fell many times","Draw horizontal line there, that is resistance","Wait for strong candle to close above line","Enter on retest of line","Put stop loss below line")
 if(step.contains("Green candle")) return listOf("Open any trading chart","Green candle means price went up","Bottom of body = open price","Top of body = close price","Big green body = buyers are strong")
 if(step.contains("Red candle")) return listOf("Red candle means price went down","Top of body = open price","Bottom of body = close price","Big red body = sellers are strong","Do not buy blindly in strong red move")
 return listOf("Prepare phone / book, sit in quiet place","Start very small: $step","Look at example above and copy the method, not the person","Do it for 30 minutes today","Write what worked and what failed","Tomorrow repeat and improve a little")
}
@Composable
fun Profile(name:String,change:(String)->Unit,unlocked:Boolean,percent:Int,doneCount:Int,back:()->Unit,payment:()->Unit){
 LazyColumn{ item{
  Text("‹ Back",color=Gold,modifier=Modifier.padding(16.dp).clickable{back()})
  TitleBlock("PROFILE","My Profile","Your progress and unlock status. Scroll down 👇")
  GoldCard{
   Text("😀",fontSize=48.sp)
   OutlinedTextField(name,change,label={Text("Your name")},modifier=Modifier.fillMaxWidth(),colors=OutlinedTextFieldDefaults.colors(focusedTextColor=Cream,unfocusedTextColor=Cream,focusedBorderColor=Gold,unfocusedBorderColor=Gold))
   Text(if(unlocked)"🔓 UNLOCKED" else "🔒 LOCKED",color=Gold,fontSize=20.sp,fontWeight=FontWeight.Bold,modifier=Modifier.padding(top=14.dp))
   Text("Progress: $percent% • $doneCount lessons done",color=Grey)
   LinearProgressIndicator(progress={percent/100f},color=Gold,trackColor=Color.DarkGray,modifier=Modifier.fillMaxWidth().padding(top=10.dp))
   if(!unlocked) Button(onClick=payment,colors=ButtonDefaults.buttonColors(containerColor=Gold),modifier=Modifier.padding(top=14.dp)){
    Text("Unlock BINX-learn",color=Black,fontWeight=FontWeight.Bold)
   }
  }
  About()
 }}
}

@Composable
fun Payment(back:()->Unit,paid:()->Unit){
 val context=LocalContext.current
 var code by remember{mutableStateOf("")}
 var error by remember{mutableStateOf("")}
 LazyColumn{ item{
  Text("‹ Back",color=Gold,modifier=Modifier.padding(16.dp).clickable{back()})
  TitleBlock("UNLOCK","Unlock All","Money, Trading and Education, full access. Scroll down 👇")
  GoldCard{
   Text("UGX 5,000",color=LightGold,fontSize=36.sp,fontWeight=FontWeight.Bold)
   Text("Send Mobile Money to:",color=Cream,modifier=Modifier.padding(top=12.dp))
   Text("0758031419",color=LightGold,fontSize=28.sp,fontWeight=FontWeight.Bold)
   Text("Name: Batondana John",color=Cream,fontSize=20.sp,fontWeight=FontWeight.Bold)
   Text("1. Send money\n2. Screenshot payment\n3. Send screenshot on WhatsApp\n4. Get unlock code",color=Grey,modifier=Modifier.padding(top=10.dp))
   Button(onClick={
    val msg=Uri.encode("Hello, I paid UGX 5,000 for BINX-learn to Batondana John 0758031419. Here is my screenshot, send me unlock code.")
    context.startActivity(Intent(Intent.ACTION_VIEW,Uri.parse("https://wa.me/256758031419?text=$msg")))
   },colors=ButtonDefaults.buttonColors(containerColor=Gold),modifier=Modifier.padding(top=16.dp)){
    Text("💬 WhatsApp 0758031419",color=Black,fontWeight=FontWeight.Bold)
   }
   Spacer(Modifier.height(18.dp))
   Text("Already paid? Enter your code:",color=Cream,fontWeight=FontWeight.Bold)
   OutlinedTextField(code,{code=it},label={Text("Unlock code")},modifier=Modifier.fillMaxWidth().padding(top=8.dp),colors=OutlinedTextFieldDefaults.colors(focusedTextColor=Cream,unfocusedTextColor=Cream,focusedBorderColor=Gold,unfocusedBorderColor=Gold))
   if(error.isNotEmpty()) Text(error,color=Color.Red,modifier=Modifier.padding(top=6.dp))
   Button(onClick={
    if(code.trim().uppercase() in setOf(
"BINX-7K4P9","BINX-2M8QX","BINX-9T3RD","BINX-5W6ZA","BINX-8N1KF",
"BINX-4J7VB","BINX-6C2HS","BINX-3P9ME","BINX-1X5TG","BINX-0Q8LU"
)) paid()  else error="❌ Wrong code. Pay first, get code on WhatsApp."
   },colors=ButtonDefaults.buttonColors(containerColor=Gold),modifier=Modifier.padding(top=12.dp)){
    Text("🔓 Unlock with Code",color=Black,fontWeight=FontWeight.Bold)
   }
  }
 }}
}

@Composable
fun About(){
 val context=LocalContext.current
 GoldCard{
  Text("🎓 About this app",color=LightGold,fontSize=20.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Bold)
  Text("BINX-learn helps you learn real money skills, step by step, anywhere, at your pace. Lessons work offline, no data needed.",color=Grey)
  Button(onClick={
   val intent=Intent(Intent.ACTION_SEND).apply{
    type="text/plain"
    putExtra(Intent.EXTRA_TEXT,"Download BINX-learn 🔥 Learn money, trading and school step by step. WhatsApp 0758031419")
   }
   context.startActivity(Intent.createChooser(intent,"Share BINX"))
  },colors=ButtonDefaults.buttonColors(containerColor=Gold),modifier=Modifier.padding(top=12.dp)){
   Text("↗ Share BINX with friend",color=Black,fontWeight=FontWeight.Bold)
  }
 }
 Spacer(Modifier.height(16.dp))
}

@Composable
fun BottomBar(tab:String,select:(String)->Unit){
 Row(Modifier.fillMaxWidth().background(Color(0xFF0B0906)).padding(vertical=10.dp),horizontalArrangement=Arrangement.SpaceAround){
  listOf("Home" to "⌂","Learn" to "📖","Trading" to "📈","Money" to "🪙").forEach{(name,icon)->
   Column(horizontalAlignment=Alignment.CenterHorizontally,modifier=Modifier.clip(RoundedCornerShape(12.dp)).background(if(tab==name)CardBg else Color.Transparent).border(if(tab==name)1.dp else 0.dp,Gold,RoundedCornerShape(12.dp)).clickable{select(name)}.padding(horizontal=14.dp,vertical=6.dp)){
    Text(icon,fontSize=20.sp)
    Text(name,color=if(tab==name)LightGold else Grey,fontSize=13.sp)
   }
  }
 }
}
