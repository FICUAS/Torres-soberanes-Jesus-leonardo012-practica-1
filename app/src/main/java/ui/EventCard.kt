package com.example.eventcard.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.eventcard.R
import com.example.eventcard.ui.theme.EventCardTheme

@Composable
fun EventDetailItem(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(dimensionResource(R.dimen.icon_container_size))
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(dimensionResource(R.dimen.radius_icon_container))
                )
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(dimensionResource(R.dimen.icon_size))
            )
        }
        Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacer_icon_text)))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composables
fun EventCard(modifier: Modifier = Modifier) {
    var isSaved by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(dimensionResource(R.dimen.radius_card)),
        elevation = CardDefaults.cardElevation(
            defaultElevation = dimensionResource(R.dimen.card_elevation)
        ),
        modifier = modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.padding_card_outer))
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.hero_height))
            ) {
                AsyncImage(
                    model = stringResource(R.string.event_image_url),
                    contentDescription = stringResource(R.string.label_event_image),
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.55f)
                                )
                            )
                        )
                )
                Surface(
                    color = MaterialTheme.colorScheme.secondary,
                    shape = RoundedCornerShape(dimensionResource(R.dimen.radius_badge)),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(dimensionResource(R.dimen.padding_badge_outer))
                ) {
                    Text(
                        text = stringResource(R.string.badge_featured),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSecondary,
                        modifier = Modifier.padding(
                            horizontal = dimensionResource(R.dimen.padding_badge_horizontal),
                            vertical = dimensionResource(R.dimen.padding_badge_vertical)
                        )
                    )
                }
                Text(
                    text = stringResource(R.string.label_event_category),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(dimensionResource(R.dimen.padding_category))
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = dimensionResource(R.dimen.padding_body_horizontal))
                    .padding(top = dimensionResource(R.dimen.padding_body_top))
            ) {
                Text(
                    text = stringResource(R.string.label_event_category),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_category_title)))
                Text(
                    text = stringResource(R.string.label_event_title),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 26.sp
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_title_organizer)))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = stringResource(R.string.label_organized_by),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = stringResource(R.string.label_organizer_name),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                }
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_organizer_desc)))
                Text(
                    text = stringResource(R.string.label_event_description),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 20.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_desc_divider)))
                HorizontalDivider(thickness = 0.5.dp)
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_divider_details)))
                EventDetailItem(
                    icon = Icons.Filled.CalendarToday,
                    text = stringResource(R.string.label_event_date)
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_between_details)))
                EventDetailItem(
                    icon = Icons.Filled.LocationOn,
                    text = stringResource(R.string.label_event_location)
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacer_details_actions)))
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = dimensionResource(R.dimen.padding_actions_horizontal))
                    .padding(bottom = dimensionResource(R.dimen.padding_actions_bottom))
            ) {
                OutlinedIconButton(
                    onClick = { },
                    shape = RoundedCornerShape(dimensionResource(R.dimen.radius_icon_button))
                ) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = stringResource(R.string.btn_share),
                        modifier = Modifier.size(dimensionResource(R.dimen.icon_size))
                    )
                }
                OutlinedIconButton(
                    onClick = { isSaved = !isSaved },
                    shape = RoundedCornerShape(dimensionResource(R.dimen.radius_icon_button))
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.Favorite
                        else Icons.Filled.FavoriteBorder,
                        contentDescription = stringResource(R.string.btn_save),
                        tint = if (isSaved) MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(dimensionResource(R.dimen.icon_size))
                    )
                }
                Button(
                    onClick = { },
                    shape = RoundedCornerShape(dimensionResource(R.dimen.radius_icon_button)),
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = dimensionResource(R.dimen.padding_btn_register_start))
                ) {
                    Text(
                        text = stringResource(R.string.btn_register),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EventCardPreview() {
    EventCardTheme {
        EventCard()
    }
}