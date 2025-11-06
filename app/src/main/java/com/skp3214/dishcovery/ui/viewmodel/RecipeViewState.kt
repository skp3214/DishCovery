package com.skp3214.dishcovery.ui.viewmodel

import com.skp3214.dishcovery.data.model.Meal

sealed class RecipeViewState {
    object Loading: RecipeViewState()
    data class Success(val recipes: List<Meal>): RecipeViewState()
    data class Error(val message: String): RecipeViewState()
}
