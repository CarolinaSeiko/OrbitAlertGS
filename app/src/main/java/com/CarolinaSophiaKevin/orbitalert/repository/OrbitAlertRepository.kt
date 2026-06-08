package com.CarolinaSophiaKevin.orbitalert.repository

import com.CarolinaSophiaKevin.orbitalert.model.Estado
import com.CarolinaSophiaKevin.orbitalert.model.Intro
import com.CarolinaSophiaKevin.orbitalert.model.Regiao

fun getIntroPages(): List<Intro> {
    return listOf(
        Intro(
            title = "Monitoramento climático",
            description = "O OrbitAlert ajuda a acompanhar riscos climáticos em diferentes regiões do Brasil."
        ),
        Intro(
            title = "Alertas por região",
            description = "Veja informações sobre chuvas, queimadas, seca, calor e enchentes."
        ),
        Intro(
            title = "Informação para prevenção",
            description = "Consulte dados simples para entender melhor os riscos ambientais."
        )
    )
}

fun getAllRegioes(): List<Regiao> {
    return listOf(
        Regiao(
            id = 1,
            title = "Região Norte",
            description = "Área com grande presença da Floresta Amazônica e monitoramento de chuvas e queimadas.",
            category = "Norte"
        ),
        Regiao(
            id = 2,
            title = "Região Nordeste",
            description = "Região com áreas litorâneas e semiáridas, com atenção para seca e ondas de calor.",
            category = "Nordeste"
        ),
        Regiao(
            id = 3,
            title = "Região Sudeste",
            description = "Região com grandes centros urbanos e riscos relacionados a chuvas fortes e enchentes.",
            category = "Sudeste"
        ),
        Regiao(
            id = 4,
            title = "Região Sul",
            description = "Região com risco de tempestades, frentes frias e enchentes em algumas áreas.",
            category = "Sul"
        ),
        Regiao(
            id = 5,
            title = "Região Centro-Oeste",
            description = "Região com presença do Cerrado e do Pantanal, com atenção para calor e queimadas.",
            category = "Centro-Oeste"
        )
    )
}

fun getAllEstados(): List<Estado> {
    return listOf(
        Estado(
            id = 1,
            title = "Amazonas",
            description = "Monitoramento de chuvas intensas e aumento no nível dos rios.",
            regiao = "Norte",
            evento = "Chuva"
        ),
        Estado(
            id = 2,
            title = "Pará",
            description = "Alerta para focos de queimadas em áreas de vegetação.",
            regiao = "Norte",
            evento = "Queimadas"
        ),
        Estado(
            id = 3,
            title = "Bahia",
            description = "Temperaturas elevadas e risco de onda de calor em algumas regiões.",
            regiao = "Nordeste",
            evento = "Calor"
        ),
        Estado(
            id = 4,
            title = "Ceará",
            description = "Período seco prolongado em áreas do sertão.",
            regiao = "Nordeste",
            evento = "Seca"
        ),
        Estado(
            id = 5,
            title = "São Paulo",
            description = "Possibilidade de tempestades e alagamentos em áreas urbanas.",
            regiao = "Sudeste",
            evento = "Tempestade"
        ),
        Estado(
            id = 6,
            title = "Rio de Janeiro",
            description = "Risco de chuvas fortes e deslizamentos em áreas de encosta.",
            regiao = "Sudeste",
            evento = "Enchente"
        ),
        Estado(
            id = 7,
            title = "Rio Grande do Sul",
            description = "Alerta para enchentes em cidades próximas a rios.",
            regiao = "Sul",
            evento = "Enchente"
        ),
        Estado(
            id = 8,
            title = "Paraná",
            description = "Instabilidade climática com risco de temporais isolados.",
            regiao = "Sul",
            evento = "Tempestade"
        ),
        Estado(
            id = 9,
            title = "Mato Grosso",
            description = "Focos de calor e risco de queimadas em áreas de vegetação.",
            regiao = "Centro-Oeste",
            evento = "Queimadas"
        ),
        Estado(
            id = 10,
            title = "Goiás",
            description = "Baixa umidade do ar e temperaturas elevadas.",
            regiao = "Centro-Oeste",
            evento = "Calor"
        )
    )
}

fun getRegiaoById(id: Int): Regiao? {
    return getAllRegioes().firstOrNull {
        it.id == id
    }
}

fun getEstadoById(id: Int): Estado? {
    return getAllEstados().firstOrNull {
        it.id == id
    }
}

fun getEstadosByRegiao(regiao: String): List<Estado> {
    return getAllEstados().filter {
        it.regiao == regiao
    }
}

fun getRegioesByTitle(title: String): List<Regiao> {
    return getAllRegioes().filter {
        it.title.contains(other = title, ignoreCase = true)
    }
}