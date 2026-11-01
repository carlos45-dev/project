package com.example.project

import com.example.project.model.AirbnbSampleData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ListingFilteringUnitTest {

    @Test
    fun testLilongweDistrictFiltering() {
        val listings = AirbnbSampleData.sampleListings
        val lilongweListings = listings.filter { it.district.equals("Lilongwe", ignoreCase = true) }

        assertTrue(lilongweListings.isNotEmpty())
        for (listing in lilongweListings) {
            assertEquals("Lilongwe", listing.district)
        }
    }

    @Test
    fun testSearchQueryFiltering() {
        val listings = AirbnbSampleData.sampleListings
        val query = "Cape Maclear"

        val searchResults = listings.filter { listing ->
            listing.location.contains(query, ignoreCase = true) ||
                    listing.title.contains(query, ignoreCase = true) ||
                    listing.description.contains(query, ignoreCase = true)
        }

        assertTrue(searchResults.isNotEmpty())
        assertTrue(searchResults.any { it.location.contains("Cape Maclear", ignoreCase = true) })
    }

    @Test
    fun testMalawiDistrictsCount() {
        val sampleListings = AirbnbSampleData.sampleListings
        val districts = sampleListings.map { it.district }.distinct()
        assertTrue(districts.contains("Lilongwe"))
        assertTrue(districts.contains("Mangochi"))
        assertTrue(districts.contains("Blantyre"))
    }

    @Test
    fun testHostUserIdIsolationFiltering() {
        val hostAId = "host_uid_A"
        val hostBId = "host_uid_B"

        val sampleFeed = listOf(
            AirbnbSampleData.sampleListings[0].copy(hostUserId = hostAId),
            AirbnbSampleData.sampleListings[1].copy(hostUserId = hostBId),
            AirbnbSampleData.sampleListings[2].copy(hostUserId = hostAId)
        )

        val hostAListings = sampleFeed.filter { it.hostUserId.equals(hostAId, ignoreCase = true) }
        val hostBListings = sampleFeed.filter { it.hostUserId.equals(hostBId, ignoreCase = true) }

        assertEquals(2, hostAListings.size)
        assertEquals(1, hostBListings.size)
    }
}
