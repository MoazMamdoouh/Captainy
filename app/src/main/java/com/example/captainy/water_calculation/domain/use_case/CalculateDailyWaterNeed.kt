package com.example.captainy.water_calculation.domain.use_case

import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import javax.inject.Inject


class CalculateDailyWaterNeed @Inject constructor() {
    operator fun invoke(user: UserInfoEntity): Int {
        var total = user.weight.toInt() * 35
        if (user.isWorkOut) total += 500
        if (user.isTakingCreatine) total += 500
        if (user.gender == "Male") total += 250
        return total.coerceIn(1500, 5000)
    }
}