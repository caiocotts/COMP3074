package ca.gbc.comp3074.lab9.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.core.net.toUri

private fun startIfPossible(context: Context, intent: Intent) {
    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    } else {
        Toast.makeText(context, "No app can open this.", Toast.LENGTH_SHORT).show()
    }
}

fun dialPhoneNumber(
    context: Context,
    phoneNumber: String
) {
    startIfPossible(context, Intent(Intent.ACTION_DIAL, "tel:$phoneNumber".toUri()))
}

fun sendEmail(context: Context, email: String) {
    startIfPossible(context, Intent(Intent.ACTION_SENDTO, "mailto:$email".toUri()))
}

fun openWebsite(context: Context, website: String) {
    val url = if (website.startsWith("http://") || website.startsWith("https://")) {
        website
    } else {
        "https://$website"
    }
    startIfPossible(context, Intent(Intent.ACTION_VIEW, url.toUri()))
}

fun openMap(context: Context, lat: String, lng: String, label: String) {
    val uri = "geo:$lat,$lng?q=$lat,$lng(${Uri.encode(label)})".toUri()
    startIfPossible(context, Intent(Intent.ACTION_VIEW, uri))
}
