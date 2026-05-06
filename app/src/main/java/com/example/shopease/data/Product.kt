package com.example.shopease.data

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val description: String,
    val rating: Float,
    val reviewCount: Int,
    val imageUrl: String,
    val bgColor: Long
)

data class CartItem(
    val product: Product,
    val quantity: Int = 1
)

val sampleProducts = listOf(
    Product(
        id = 1,
        name = "Classic White Tee",
        category = "Tops",
        price = 24.99,
        description = "A wardrobe essential. Made from 100% premium cotton with a relaxed fit. Soft, breathable, and perfect for any outfit.",
        rating = 4.8f,
        reviewCount = 3241,
        imageUrl = "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=600&q=80&fit=crop",
        bgColor = 0xFFE8E8E8
    ),
    Product(
        id = 2,
        name = "Slim Fit Jeans",
        category = "Bottoms",
        price = 59.99,
        description = "Modern slim fit with just the right amount of stretch. Mid-rise waist, tapered leg, available in classic indigo wash.",
        rating = 4.6f,
        reviewCount = 1872,
        imageUrl = "https://images.unsplash.com/photo-1542272604-787c3835535d?w=600&q=80&fit=crop",
        bgColor = 0xFF9EB3C2
    ),
    Product(
        id = 3,
        name = "Oversized Hoodie",
        category = "Tops",
        price = 49.99,
        description = "Super soft fleece-lined hoodie with a roomy fit. Kangaroo pocket, adjustable drawstring hood. Great for lounging or layering.",
        rating = 4.9f,
        reviewCount = 2109,
        imageUrl = "https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=600&q=80&fit=crop",
        bgColor = 0xFFD4C5B0
    ),
    Product(
        id = 4,
        name = "Leather Crossbody Bag",
        category = "Bags",
        price = 89.99,
        description = "Genuine leather crossbody with adjustable strap and gold-tone hardware. Fits your phone, wallet, and essentials with ease.",
        rating = 4.7f,
        reviewCount = 987,
        imageUrl = "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?w=600&q=80&fit=crop",
        bgColor = 0xFFC4A882
    ),
    Product(
        id = 5,
        name = "Floral Summer Dress",
        category = "Dresses",
        price = 44.99,
        description = "Lightweight chiffon dress with a vibrant floral print. Flowy A-line silhouette with a smocked waist. Perfect for warm days.",
        rating = 4.7f,
        reviewCount = 1456,
        imageUrl = "https://images.unsplash.com/photo-1515372039744-b8f02a3ae446?w=600&q=80&fit=crop",
        bgColor = 0xFFE8C4C4
    ),
    Product(
        id = 6,
        name = "Wool Blend Coat",
        category = "Outerwear",
        price = 129.99,
        description = "Structured double-breasted coat in a warm wool blend. Notched lapels, two side pockets, and a belted waist for a tailored look.",
        rating = 4.8f,
        reviewCount = 654,
        imageUrl = "https://images.unsplash.com/photo-1539533018447-63fcce2678e3?w=600&q=80&fit=crop",
        bgColor = 0xFFC8C0B8
    ),
    Product(
        id = 7,
        name = "Canvas Tote Bag",
        category = "Bags",
        price = 29.99,
        description = "Sturdy cotton canvas tote with reinforced handles and an interior zip pocket. Roomy enough for groceries, books, or a day out.",
        rating = 4.5f,
        reviewCount = 743,
        imageUrl = "https://images.unsplash.com/photo-1544816565-aa8c1166648f?w=600&q=80&fit=crop",
        bgColor = 0xFFE8E0D0
    ),
    Product(
        id = 8,
        name = "Cargo Trousers",
        category = "Bottoms",
        price = 54.99,
        description = "Relaxed-fit cargo trousers with six pockets and adjustable ankle ties. Made from durable cotton twill in a neutral khaki tone.",
        rating = 4.6f,
        reviewCount = 1123,
        imageUrl = "https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?w=600&q=80&fit=crop",
        bgColor = 0xFFD4C8A8
    )
)
