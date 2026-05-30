package com.example.data.repository

import com.example.data.local.dao.StreakDao
import com.example.data.local.entity.StreakEntry
import com.example.data.mock.MockStreakData
import com.example.data.mock.StreakDay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class StreakRepository(private val streakDao: StreakDao) {
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    val streakHistoryFlow: Flow<List<StreakDay>> = streakDao.getAllStreakEntries()
        .map { dbEntries ->
            val dbMap = dbEntries.associate { it.dateString to it.studied }
            val baseMock = MockStreakData.calendarData
            
            // Merge mock data with database records
            // If database records exist, override mock dates or append them
            val mergedList = baseMock.map { mockDay ->
                val dateStr = mockDay.date.format(dateFormatter)
                if (dbMap.containsKey(dateStr)) {
                    StreakDay(mockDay.date, dbMap[dateStr] == true)
                } else {
                    mockDay
                }
            }.toMutableList()

            // Also add database entries that are outside mock data's 30-day range
            val mockDates = baseMock.map { it.date }.toSet()
            dbEntries.forEach { dbEntry ->
                val parsedDate = LocalDate.parse(dbEntry.dateString, dateFormatter)
                if (!mockDates.contains(parsedDate)) {
                    mergedList.add(StreakDay(parsedDate, dbEntry.studied))
                }
            }

            mergedList.sortedBy { it.date }
        }

    suspend fun recordStudySession(date: LocalDate) {
        val dateString = date.format(dateFormatter)
        streakDao.insertStreakEntry(StreakEntry(dateString = dateString, studied = true))
    }

    suspend fun checkAndUpdateStreakOnAppOpen(): Int {
        val todayStr = LocalDate.now().format(dateFormatter)
        val latest = streakDao.getLatestStreakEntry()
        if (latest == null || latest.dateString != todayStr) {
            streakDao.insertStreakEntry(StreakEntry(dateString = todayStr, studied = true))
            return 1
        }
        return 0
    }
}
