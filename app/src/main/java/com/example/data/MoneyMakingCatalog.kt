package com.example.data

import androidx.annotation.DrawableRes
import com.example.R

data class MoneyStep(
    val number: Int,
    @DrawableRes val imageRes: Int,
    val shortLine: String,
)

data class MoneyMethod(
    val id: String,
    val title: String,
    val shortTag: String,
    val estEarningUgx: String,
    @DrawableRes val coverRes: Int,
    val steps: List<MoneyStep>,
)

object MoneyMakingCatalog {
    const val UNLOCK_PRICE_LABEL = "5,000 UGX"

    val methods: List<MoneyMethod> = listOf(
        MoneyMethod(
            id = "dropshipping",
            title = "Dropshipping",
            shortTag = "Zero stock",
            estEarningUgx = "UGX 300k–1.5M / mo",
            coverRes = R.drawable.img_phone_commerce,
            steps = listOf(
                MoneyStep(1, R.drawable.img_phone_commerce, "Pick trending Kampala products people buy daily."),
                MoneyStep(2, R.drawable.img_hero_money, "Partner with a trusted Kikuubo or downtown supplier."),
                MoneyStep(3, R.drawable.img_phone_creator, "Post short clips on TikTok and WhatsApp Status."),
                MoneyStep(4, R.drawable.img_course_money, "Collect Mobile Money first, then dispatch a rider."),
            ),
        ),
        MoneyMethod(
            id = "whatsapp_selling",
            title = "WhatsApp Status Selling",
            shortTag = "Daily buyers",
            estEarningUgx = "UGX 200k–900k / mo",
            coverRes = R.drawable.img_course_money,
            steps = listOf(
                MoneyStep(1, R.drawable.img_phone_commerce, "Save clean supplier photos of fast-moving items."),
                MoneyStep(2, R.drawable.img_phone_creator, "Post five sharp status updates every morning."),
                MoneyStep(3, R.drawable.img_course_money, "Show one clear price and fast delivery note."),
                MoneyStep(4, R.drawable.img_hero_money, "Confirm MTN or Airtel payment before sending out."),
            ),
        ),
        MoneyMethod(
            id = "affiliate_marketing",
            title = "Affiliate Marketing",
            shortTag = "Earn commission",
            estEarningUgx = "UGX 150k–1.2M / mo",
            coverRes = R.drawable.img_hero_money,
            steps = listOf(
                MoneyStep(1, R.drawable.img_hero_money, "Join trusted Uganda online shops or brand offers."),
                MoneyStep(2, R.drawable.img_phone_creator, "Film quick honest clips showing each item in use."),
                MoneyStep(3, R.drawable.img_phone_commerce, "Share your tracking link in bios and chats."),
                MoneyStep(4, R.drawable.img_course_money, "Get paid a cut on every completed buyer order."),
            ),
        ),
        MoneyMethod(
            id = "tiktok_editing",
            title = "TikTok & Reels Editing",
            shortTag = "High demand",
            estEarningUgx = "UGX 250k–1.2M / mo",
            coverRes = R.drawable.img_phone_creator,
            steps = listOf(
                MoneyStep(1, R.drawable.img_phone_creator, "Practice clean cuts, captions, and sound in CapCut."),
                MoneyStep(2, R.drawable.img_course_design, "Build three crisp sample clips right on your phone."),
                MoneyStep(3, R.drawable.img_phone_commerce, "Pitch local salons, shops, and creators in DMs."),
                MoneyStep(4, R.drawable.img_hero_money, "Sell weekly edit packs paid by Mobile Money."),
            ),
        ),
        MoneyMethod(
            id = "social_media_mgmt",
            title = "Social Media Management",
            shortTag = "Monthly retainers",
            estEarningUgx = "UGX 400k–1.8M / mo",
            coverRes = R.drawable.img_course_design,
            steps = listOf(
                MoneyStep(1, R.drawable.img_course_design, "Pick one niche like cafes, boutiques, or gyms."),
                MoneyStep(2, R.drawable.img_phone_creator, "Batch simple posts and reels for the full week."),
                MoneyStep(3, R.drawable.img_phone_commerce, "Reply to buyer messages fast and track orders."),
                MoneyStep(4, R.drawable.img_hero_money, "Charge a steady monthly fee per business page."),
            ),
        ),
        MoneyMethod(
            id = "freelance_design_writing",
            title = "Freelance Design & Writing",
            shortTag = "Remote clients",
            estEarningUgx = "UGX 300k–2M / mo",
            coverRes = R.drawable.img_phone_tutor,
            steps = listOf(
                MoneyStep(1, R.drawable.img_course_design, "Design flyers or write captions from your phone."),
                MoneyStep(2, R.drawable.img_phone_tutor, "Keep your five best samples in one neat folder."),
                MoneyStep(3, R.drawable.img_hero_study, "Offer quick gigs to local shops and online boards."),
                MoneyStep(4, R.drawable.img_course_money, "Deliver on time and take half upfront via MoMo."),
            ),
        ),
        MoneyMethod(
            id = "online_tutoring",
            title = "Online Tutoring",
            shortTag = "Share skills",
            estEarningUgx = "UGX 200k–1M / mo",
            coverRes = R.drawable.img_course_education,
            steps = listOf(
                MoneyStep(1, R.drawable.img_course_education, "Choose one subject you explain clearly, like math."),
                MoneyStep(2, R.drawable.img_phone_tutor, "Teach short voice-note or video lessons on WhatsApp."),
                MoneyStep(3, R.drawable.img_hero_study, "Post one free study tip daily to reach parents."),
                MoneyStep(4, R.drawable.img_hero_money, "Collect weekly fees before each lesson block."),
            ),
        ),
        MoneyMethod(
            id = "mobile_reselling_photo",
            title = "Product Photos & Reselling",
            shortTag = "Quick cash",
            estEarningUgx = "UGX 250k–1M / mo",
            coverRes = R.drawable.img_hero_study,
            steps = listOf(
                MoneyStep(1, R.drawable.img_phone_creator, "Shoot crisp product photos by a bright window."),
                MoneyStep(2, R.drawable.img_phone_commerce, "Clean the background and add sharp simple text."),
                MoneyStep(3, R.drawable.img_course_design, "Sell photo packs to busy market traders nearby."),
                MoneyStep(4, R.drawable.img_course_money, "Reinvest early profit into your own resale stock."),
            ),
        ),
    )

    fun findById(id: String): MoneyMethod? = methods.firstOrNull { it.id == id }
}
