package com.example.firstcomposeproject

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstcomposeproject.ui.theme.AvatarCircle
import com.example.firstcomposeproject.ui.theme.AvatarInitials
import com.example.firstcomposeproject.ui.theme.FirstComposeProjectTheme

private val AvatarSize = 96.dp
private val PhotoWidth = 136.dp
private val PhotoHeight = 88.dp


@Composable
fun ContactDetails(
    contact: Contact,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ContactAvatar(contact = contact)

        Spacer(modifier = Modifier.height(16.dp))


        ContactName(contact = contact)

        Spacer(modifier = Modifier.height(48.dp))


        InfoRow(
            label = stringResource(R.string.phone),
            value = contact.phone
        )

        Spacer(modifier = Modifier.height(16.dp))


        InfoRow(
            label = stringResource(R.string.address),
            value = contact.address
        )


        val email = contact.email
        if (!email.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(16.dp))
            InfoRow(
                label = stringResource(R.string.email),
                value = email
            )
        }
    }
}


@Composable
private fun ContactAvatar(
    contact: Contact,
    modifier: Modifier = Modifier
) {
    val imageRes = contact.imageRes

    if (imageRes != null) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = stringResource(R.string.contact_photo),
            modifier = modifier.size(width = PhotoWidth, height = PhotoHeight),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = modifier.size(AvatarSize),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = stringResource(R.string.contact_initials),
                tint = AvatarCircle,
                modifier = Modifier.fillMaxSize()
            )
            Text(
                text = contactInitials(contact),
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium,
                color = AvatarInitials
            )
        }
    }
}


@Composable
private fun ContactName(
    contact: Contact,
    modifier: Modifier = Modifier
) {
    val fullName = buildString {
        append(contact.name)
        contact.surname?.takeIf { it.isNotBlank() }?.let {
            append(' ').append(it)
        }
        append(' ').append(contact.familyName)
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = fullName,

            modifier = Modifier.weight(1f, fill = false),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        if (contact.isFavorite) {
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                painter = painterResource(id = android.R.drawable.star_big_on),
                contentDescription = stringResource(R.string.favorite_contact),

                tint = Color.Unspecified,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}


@Composable
private fun InfoRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "$label:",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End,
            fontStyle = FontStyle.Italic,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = value.ifBlank { stringResource(R.string.no_data) },
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Start,
            fontSize = 14.sp
        )
    }
}


private fun contactInitials(contact: Contact): String =
    (contact.name.take(1) + contact.familyName.take(1)).uppercase()




@Preview(name = "ProfileWithoutPhotoPreview - portrait", showBackground = true)
@Composable
private fun ProfileWithoutPhotoPreview() {
    FirstComposeProjectTheme {
        ContactDetails(
            contact = Contact(
                name = "Евгений",
                surname = "Андреевич",
                familyName = "Лукашин",
                imageRes = null,
                isFavorite = true,
                phone = "+7 495 495 95 95",
                address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                email = "ELukashin@practicum.ru"
            )
        )
    }
}


@Preview(name = "ProfileWithPhotoPreview - portrait", showBackground = true)
@Composable
private fun ProfileWithPhotoPreview() {
    FirstComposeProjectTheme {
        ContactDetails(
            contact = Contact(
                name = "Василий",
                surname = null,
                familyName = "Кузякин",
                imageRes = R.drawable.photo,
                isFavorite = false,
                phone = "",
                address = "Ивановская область, дер. Крутово, д. 4",
                email = null
            )
        )
    }
}