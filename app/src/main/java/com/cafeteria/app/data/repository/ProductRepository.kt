package com.cafeteria.app.data.repository

import android.util.Log
import com.cafeteria.app.data.model.Product
import com.cafeteria.app.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository para gerenciar os dados dos produtos de café
 * Com fallback de dados mockados caso a API esteja fora do ar
 */
@Singleton
class ProductRepository @Inject constructor(
    private val apiService: ApiService
) {
    private val TAG = "ProductRepository"

    /**
     * Busca produtos de café da API
     * Em caso de erro, usa dados mockados
     */
    suspend fun getProducts(): Result<List<Product>> = withContext(Dispatchers.IO) {
        try {
            Log.d(TAG, "Tentando buscar produtos da API...")
            val response = apiService.getProducts()

            if (response.isSuccessful && response.body() != null) {
                val products = response.body()!!
                Log.d(TAG, "Sucesso! ${products.size} produtos carregados")
                Result.success(products)
            } else {
                val errorMsg = "Erro HTTP ${response.code()}: ${response.message()}"
                Log.e(TAG, errorMsg)

                // Se API falhar, usa dados mockados
                Log.d(TAG, "Usando dados mockados...")
                Result.success(getMockedProducts())
            }
        } catch (e: Exception) {
            Log.e(TAG, "Erro ao buscar produtos: ${e.message}", e)

            // Em caso de exceção, usa dados mockados
            Log.d(TAG, "Usando dados mockados devido a erro...")
            Result.success(getMockedProducts())
        }
    }

    /**
     * Dados mockados para usar quando a API estiver offline
     */
    private fun getMockedProducts(): List<Product> {
        return listOf(
            Product(
                id = 1,
                name = "Café Expresso Italiano",
                description = "Um café encorpado e intenso, perfeito para quem aprecia um expresso autêntico com notas de chocolate amargo.",
                price = 29.90,
                imageUrl = "https://images.unsplash.com/photo-1514432324607-a09d9b4aefdd?w=400",
                region = "Itália",
                weight = 250,
                flavorProfile = listOf("Chocolate Amargo", "Nozes", "Caramelo"),
                grindOption = listOf("Grãos", "Moído Fino", "Moído Médio"),
                roastLevel = 5
            ),
            Product(
                id = 2,
                name = "Café Arábica Colombiano",
                description = "Café suave e aromático das montanhas colombianas, com acidez equilibrada e notas frutadas.",
                price = 34.90,
                imageUrl = "https://images.unsplash.com/photo-1447933601403-0c6688de566e?w=400",
                region = "Colômbia",
                weight = 250,
                flavorProfile = listOf("Frutas Cítricas", "Caramelo", "Açúcar Mascavo"),
                grindOption = listOf("Grãos", "Moído Médio", "Moído Grosso"),
                roastLevel = 3
            ),
            Product(
                id = 3,
                name = "Café Etíope Yirgacheffe",
                description = "Café premium com notas florais e cítricas, cultivado nas terras altas da Etiópia.",
                price = 45.90,
                imageUrl = "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=400",
                region = "Etiópia",
                weight = 250,
                flavorProfile = listOf("Floral", "Frutas Vermelhas", "Limão"),
                grindOption = listOf("Grãos", "Moído Fino", "Moído Médio"),
                roastLevel = 2
            ),
            Product(
                id = 4,
                name = "Café Brasileiro Santos",
                description = "Café brasileiro clássico, com corpo médio e sabor suave, ideal para o dia a dia.",
                price = 24.90,
                imageUrl = "https://images.unsplash.com/photo-1509042239860-f550ce710b93?w=400",
                region = "Brasil - Santos",
                weight = 500,
                flavorProfile = listOf("Chocolate ao Leite", "Nozes", "Mel"),
                grindOption = listOf("Grãos", "Moído Médio", "Moído Grosso"),
                roastLevel = 3
            ),
            Product(
                id = 5,
                name = "Café Sumatra Mandheling",
                description = "Café indonésio com corpo pesado e baixa acidez, notas terrosas e herbáceas.",
                price = 39.90,
                imageUrl = "https://images.unsplash.com/photo-1511920170033-f8396924c348?w=400",
                region = "Indonésia - Sumatra",
                weight = 250,
                flavorProfile = listOf("Terroso", "Especiarias", "Chocolate"),
                grindOption = listOf("Grãos", "Moído Médio", "Moído Grosso"),
                roastLevel = 4
            ),
            Product(
                id = 6,
                name = "Café Costa Rica Tarrazu",
                description = "Café premium da região de Tarrazu, conhecido por sua acidez brilhante e sabor limpo.",
                price = 42.90,
                imageUrl = "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?w=400",
                region = "Costa Rica",
                weight = 250,
                flavorProfile = listOf("Cítrico", "Mel", "Frutas Tropicais"),
                grindOption = listOf("Grãos", "Moído Fino", "Moído Médio"),
                roastLevel = 2
            ),
            Product(
                id = 7,
                name = "Café Guatemalteco Antigua",
                description = "Café complexo e aromático, com notas de chocolate e especiarias das terras vulcânicas.",
                price = 38.90,
                imageUrl = "https://images.unsplash.com/photo-1497935586351-b67a49e012bf?w=400",
                region = "Guatemala",
                weight = 250,
                flavorProfile = listOf("Chocolate", "Especiarias", "Frutas Secas"),
                grindOption = listOf("Grãos", "Moído Médio", "Moído Grosso"),
                roastLevel = 3
            ),
            Product(
                id = 8,
                name = "Café Kona Havaiano",
                description = "Café raro e premium do Havaí, com sabor suave e notas delicadas de frutas.",
                price = 89.90,
                imageUrl = "https://images.unsplash.com/photo-1506619216599-9d16d0903dfd?w=400",
                region = "Havaí - Kona",
                weight = 200,
                flavorProfile = listOf("Frutas Tropicais", "Baunilha", "Mel"),
                grindOption = listOf("Grãos", "Moído Fino", "Moído Médio"),
                roastLevel = 2
            ),
            Product(
                id = 9,
                name = "Café Descafeinado Premium",
                description = "Café sem cafeína com todo o sabor preservado, ideal para qualquer hora do dia.",
                price = 32.90,
                imageUrl = "https://images.unsplash.com/photo-1459755486867-b55449bb39ff?w=400",
                region = "Brasil",
                weight = 250,
                flavorProfile = listOf("Chocolate", "Nozes", "Caramelo"),
                grindOption = listOf("Grãos", "Moído Médio", "Moído Grosso"),
                roastLevel = 3
            ),
            Product(
                id = 10,
                name = "Café Blend Gourmet",
                description = "Blend especial de cafés selecionados, equilibrado e aromático para todos os paladares.",
                price = 35.90,
                imageUrl = "https://images.unsplash.com/photo-1442512595331-e89e73853f31?w=400",
                region = "Blend Internacional",
                weight = 500,
                flavorProfile = listOf("Equilibrado", "Chocolate", "Frutas", "Nozes"),
                grindOption = listOf("Grãos", "Moído Fino", "Moído Médio", "Moído Grosso"),
                roastLevel = 3
            )
        )
    }
}
