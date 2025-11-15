package com.daviddev.ahp

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle


// Datos de ejemplo para las pantallas con texto formateado
data class ScreenData(
    val id: String,
    val title: String,
    val imageRes: Int,
    val formattedDescription: AnnotatedString
)

// Estructura para el menú en árbol
sealed class MenuNode {
    data class SimpleItem(
        val id: String,
        val title: String,
        val screenId: String
    ) : MenuNode()

    data class Category(
        val id: String,
        val title: String,
        val children: List<MenuItem>
    ) : MenuNode()
}

data class MenuItem(
    val id: String,
    val title: String,
    val screenId: String
)

val menuCategories = listOf(
    MenuNode.SimpleItem("intro", "Introducción", "screen1"),
    MenuNode.Category(
        id = "categoria1",
        title = "Sobre Nosotros",
        children = listOf(
            MenuItem("item1", "Misión", "screen2"),
            MenuItem("item3", "Visión", "screen3"),
            MenuItem("item4", "Objeto Social", "screen4"),
            MenuItem("item5", "Valores Compartidos", "screen5")
        )
    ),
    // MenuNode.SimpleItem("ayuda", "Valores compartidos", "screen5"),
    MenuNode.Category(
        id = "Servicios",
        title = "Servicios",
        children = listOf(
            MenuItem("item6", "Acceso al Documento", "screen6"),

            MenuItem("item6", "Reproducción Documental", "screen6.1"),

            MenuItem("item6", "Información en régimen de búsqueda retrospectiva", "screen6.2"),
            MenuItem("item6", "Información indicativa", "screen6.3"),
            MenuItem("item6", "Formación de usuarios", "screen6.4"),
            MenuItem("item6", "Información a la comunidad", "screen6.5"),
            MenuItem("item6", "Servicios complementarios", "screen6.6"),


           /* MenuItem("item7", "Reprografía", "screen7"),
            MenuItem("item8", "Capacitación", "screen8"),
            MenuItem("item9", "Tarifas Diferenciadas", "screen9")

            */
        )
    ),
    MenuNode.SimpleItem("Fondos Documentales", "Fondos Documentales", "screen10"),

    MenuNode.Category(
        id = "Grupos_de_trabajo",
        title = "Áreas de Trabajo",
        children = listOf(
            MenuItem("item10", "Sala de Consulta", "screen11"),
            MenuItem("item11", "Servicios Informativos: ", "screen12"),
            MenuItem("item12", "Informatización y Automatización", "screen13"),
            MenuItem("item5", "Procesos Técnicos", "screen14"),
            MenuItem("item13", "Conservación y Restauración", "screen15")
        )
    ),
    MenuNode.SimpleItem("contacto", "Reconocimientos", "screen15.1"),
    MenuNode.SimpleItem("contacto", "Contacto", "screen16")
)

val screensList = listOf(
    ScreenData(
        "screen1",
        "Introducción",
        R.drawable.banner3,
        buildAnnotatedString {
            /* withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Bienvenido a la Pantalla 1\n\n")
             }*/
            //append("Los Archivos Históricos son los más conocidos en el Sistema Institucional de Archivos por su larga vida al servicio de la investigación y la cultura. A ellos se les ha de transferir la documentación que deba conservarse permanentemente. Pueden almacenar documentos históricos recibidos por donación, depósito, transferencia y adquisición. Los usuarios por excelencia de este tipo de archivo son los investigadores interesados en el valor secundario que han adquirido los documentos al final de su ciclo de vida.\n\n")
            //append("El archivo histórico provincial de Villa Clara, ha diversificado gradualmente sus actividades de servicio a la investigación académica y ha comenzado a desarrollar tareas cada vez más relacionadas con la educación, la cultura, la protección del patrimonio documental y la promoción cultural hacia la comunidad, adaptando sus servicios a las exigencias de los tiempos actuales.\n\n")
            append("Los archivos históricos constituyen la memoria documental de los pueblos, resguardando testimonios escritos que permiten comprender la evolución social, política, económica y cultural de una nación o comunidad. Estos archivos son custodios del patrimonio documental garantizando la preservación y transmisión de información valiosa desde épocas remotas hasta la contemporaneidad.\n" +
                    "\n" +
                    "Son entidades donde fluye la información que un día se convertirá en conocimiento, tanto individual como colectivo. Centros que trabajan con la premisa de la protección de datos y propiedad intelectual, velando por los derechos de protección de datos de los ciudadanos, de las organizaciones, así como por los derechos de propiedad intelectual.\n" +
                    "\n" +
                    "Impulsan la investigación histórica y científica, estando abiertos a investigadores para que conviertan toda la información contenida en conocimiento puesto a disposición de la sociedad.\n" +
                    "\n" +
                    "Sin dejar de mencionar su importante papel en la gestión documental de las organizaciones, ya que los archivos identifican, describen, organizan, conservan y difunden los documentos que atesoran, a su vez son garantes de la transparencia de una administración a través de los documentos que ésta genera.\n\n")

            append("El Archivo Histórico Provincial de Villa Clara, ha diversificado gradualmente sus actividades de servicio a la investigación académica y ha comenzado a desarrollar tareas cada vez más relacionadas con la educación, la cultura, la protección del patrimonio documental y la promoción cultural hacia la comunidad, adaptando sus servicios a las exigencias de los tiempos actuales.\n\n")

            /* withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Características principales:\n")
             }
             append("• Navegación fluida\n")
             append("• Diseño moderno\n")
             append("• Funcionalidad completa\n\n")
             withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Nota importante: ")
             }
             append("Esta aplicación utiliza deeplinks para navegación.")*/
        }
    ),
    ScreenData(
        "screen2",
        "Misión",
        R.drawable.libro,
        buildAnnotatedString {
            /* withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Pantalla 2 - Contenido Detallado\n\n")
             }*/
            append("El Archivo Histórico Provincial de Villa Clara gestiona el atesoramiento, conservación, procesamiento y difusión de la memoria documental que constituye legado histórico de la nación, para la prestación de servicios de información a la sociedad, con tecnología adecuada y profesionales especializados, utilizando la ciencia y la innovación en la actividad archivística según lo legislado.\n\n")
            /* withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Secciones disponibles:\n")
             }
             append("1. Introducción general\n")
             append("2. Detalles técnicos\n")
             append("3. Ejemplos prácticos\n\n")
             withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Importante: ")
             }
             append("Revisa cada sección cuidadosamente.")*/
        }
    ),
    ScreenData(
        "screen3",
        "Visión",
        R.drawable.libro,
        buildAnnotatedString {
            /* withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Pantalla 3 - Información Adicional\n\n")
             }*/
            append("El Archivo Histórico Provincial de Villa Clara trabaja con apego a lo establecido por la legislación vigente en la gestión del atesoramiento, conservación, procesamiento y difusión de la memoria documental, prestando servicios de información con alto valor agregado en función de la sociedad.\n\n")
            /* withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Puntos clave:\n")
             }
             append("→ Contenido actualizado\n")
             append("→ Interfaz mejorada\n")
             append("→ Mejor experiencia de usuario\n\n")
             withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                 append("Conclusión: ")
             }
             append("Esta pantalla ofrece valor agregado al usuario.")*/
        }
    ),
    ScreenData(
        "screen4",
        "Objeto social",
        R.drawable.libro,
        buildAnnotatedString {
            /*  withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                  append("Pantalla 4 - Contenido Específico\n\n")
              }*/
            append("\t✓ Atesorar, organizar, custodiar, conservar y difundir la documentación de valor histórico o permanente correspondiente a su territorio.\n\n" +
                    "\t✓ Coordinar y controlar el funcionamiento del sistema de archivos de su territorio.\n\n" +
                    "\t✓ Coordinar la formación y desarrollo de los recursos humanos del sistema de archivos de su territorio.\n\n" +
                    "\t✓ Poner la información de sus fondos y colecciones al servicio del público, previa solicitud por escrito del interesado y autorización por el director del archivo correspondiente.\n\n" +
                    "\t✓ Prestar servicios de referencia y diseminación selectiva de la información a personas naturales y jurídicas cubanas en pesos cubanos y extranjeras en peso convertible.\n\n" +
                    "\t✓ Ofrecer servicios de asesoría, consultoría, y de organización, tanto en materia de archivos como de preservación del patrimonio documental a organismos, instituciones u organizaciones cubanas en pesos cubanos y a personas jurídicas extranjeras en pesos convertibles.\n\n" +
                    "\t✓ Brinda servicios de restauración documental y encuadernación\n\n")
            /*append("")
            append("")
            append("✓ Funcionalidad avanzada\n")
            append("✓ Funcionalidad avanzada\n")
            append("✓ Funcionalidad avanzada\n")
            append("✓ Funcionalidad avanzada\n")
            append("✓ Funcionalidad avanzada\n")
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Elementos destacados:\n")
            }
            append("✓ Funcionalidad avanzada\n")
            append("✓ Diseño responsive\n")
            append("✓ Optimización de rendimiento\n\n")
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Recomendación: ")
            }
            append("Explora todas las opciones disponibles.")*/
        }
    ),
    ScreenData(
        "screen5",
        "Valores compartidos",
        R.drawable.libro,
        buildAnnotatedString {
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("1.\tSentido de pertenencia\n\n")
            }
            append("El sentido de pertenencia es la identificación subjetiva que los trabajadores experimentan respecto a la organización, en donde se sienten cómodos, aceptados, es decir, sintiéndose que pertenecen a ella.  \n\n")

            append("Modo de actuación:\n\n")
            append("✓ Demostración de orgullo por los éxitos de la organización.\n" +
                    "✓ Mostrar preocupación y ocupación sincera ante las dificultades del colectivo.  \n" +
                    "✓ Asumir como propios los asuntos de la organización, sentirse reconocido y comprometido con sus resultados.\n\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("2.\tTrabajo en equipo\n\n")
            }
            append("El trabajo en equipo es un aspecto crucial en cualquier organización o proyecto. Implica que los miembros de un grupo trabajen juntos para alcanzar un objetivo común, compartiendo tareas, ideas y responsabilidades. \n\n")

            append("Modo de actuación:\n\n")
            append("✓ Aceptar y valorar las diferencias y competencias de otros.\n")
            append("✓ Utilizar el liderazgo para trabajar.\n")
            append("✓ Integrarse y actuar en consecuencia con las metas y objetivos comunes de forma colegiada. \n")
            append("✓ Asumir los criterios de la mayoría y aportar criterios propios. \n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("3.\tProfesionalidad \n\n")
            }
            append("La profesionalidad, conjunto de comportamientos y actitudes que tienen las personas en su entorno laboral.\n\n")

            append("Modo de Actuación:\n\n")
            append("✓ Destacarse por comportamientos, actitudes y valores sustentados en la formación, experiencia y calidad del trabajo realizado. \n")
            append("✓ Cumplir con compromisos y retos del trabajo diario, aportando en ello conocimientos y habilidades personales. \n\n\n")


            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("4.\t Orientación al cliente\n\n")
            }
            append(" Es conocer, resolver y satisfacer con un alto estándar de calidad y eficiencia las necesidades y expectativas de usuarios y otros clientes con las tecnologías y herramientas disponibles.\n\n")

            append("Modo de actuación:\n\n")
            append("✓ Ponerse en función de las necesidades de usuarios y clientes .\n")
            append("✓ Anticiparse de ser posible a sus necesidades y demandas.\n")
            append("✓ Construir relaciones de largo plazo con los clientes. \n\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("5.\t Respeto ambiental  \n\n")
            }
            append("El respeto al medio ambiente es una actitud y práctica que implica la conservación y cuidado de nuestro entorno natural. Este respeto puede manifestarse de diversas formas y es fundamental para la sostenibilidad de nuestra sociedad\n\n")
            append("Modo de actuación:\n\n")
            append("✓ Reconocer los principios éticos que impulsan la toma de decisiones y la realización de acciones relacionadas con el desarrollo sostenible.\n")
            append("✓ Promover y ejecutar los beneficios que genera la actividad profesional en el ámbito medioambiental.\n")
            append("✓ Tener en cuenta las implicaciones económicas y sociales de la labor que se realiza. \n")
            append("✓ Saber reconocer los problemas ambientales y actuar sobre ellos según las posibilidades.\n")


        }


    ),
    ScreenData(
        "screen6",
        "\t  Servicios de acceso al documento\n\n",
        R.drawable.libro,
        buildAnnotatedString {
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Préstamo de documentos \n\n")
            }
            append("Préstamo Interno.\n")
            append("Sala de consulta.\n\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Servicio de Referencia \n\n")
            }
            append("Consulta y Referencia (Virtual y Presencial).\n\n\n")



        }


    ),
    ScreenData(
        "screen6.1",
        "\t  Servicios de reproducción documental\n\n",
        R.drawable.libro,
        buildAnnotatedString {
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("Certificación de documentos, para las personas naturales y jurídicas, tanto cubanas como extranjeras, con residencia permanente en el territorio de la República de Cuba, abonan en Pesos Cubanos, CUP, las tarifas siguientes:\n\n")
                        }
                        append("✓ Búsqueda de información en Fondo Protocolos Notariales \t\$60.00\n\n")
                        append("✓ Certificación parcial de escritura notarial \t\$300.00 \n\n")
                        append("✓ Certificación literal de escritura notarial \$40.00 por cuartilla + \$5.00 por cada año de antiguedad \n\n")
                        append("✓ Certificación de información de otros fondos \$220.00\n\n\n")

                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append("Certificación de documentos, para las personas naturales y jurídicas extranjeras, con residencia en el exterior; abonan en Pesos Cubanos , las tarifas siguientes:\n\n")
                        }
                        append("✓ Búsqueda de información en Fondo Protocolos Notariales \$240.00\n\n")
                        append("✓ Certificación parcial de escritura notarial \$2400.00\n\n")
                        append("✓ Certificación literal de escritura notarial \$240.00 por cuartilla + \$24.00 por cada año de antiguedad\n\n")
                        append("✓ Certificación de información de otros fondos \$1680.00\n\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Los servicios archivísticos especializados de Reprografía, para las personas naturales y jurídicas, tanto cubanas como extranjeras, con residencia permanente en Cuba, abonan en Pesos Cubanos, CUP, las tarifas siguientes: \n\n")
            }
            append("✓ Trascripción literal de documentos paleográficos \$40.00 por cuartilla\n\n")
            append("✓ Digitalización de docuentos \$25.00 por imagen\n\n")
            append("✓ Digitalización de Fotografías \$25.00 por imagen\n\n")
            append("✓ Impresión de documentos \$5.00 por cuartilla\n\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Los servicios archivísticos especializados de reprografía, para las personas naturales y jurídicas extranjeras, con residencia en el exterior; abonan en Pesos Cubanos, las tarifas siguientes:\n\n")
            }
            append("✓ Trascripción literal de documentos paleográficos \$240.00 por curtilla\n\n")
            append("✓ Digitalización de documentos \$120.00 por imagen\n\n")
            append("✓ Digitalización de Fotografías \$120.00 por imagen\n\n")
            append("✓ Impresición de documentos \$24.00 por cuartilla\n\n")

        }


    ),

    ScreenData(
        "screen6.2",
        "\t Servicios de información en régimen de búsqueda retrospectiva\n\n",
        R.drawable.libro,
        buildAnnotatedString {

            append("✓ Bibliografías \n\n")
            append("✓ Paquetes Informativos \n\n")
            append("✓ Guías de fuentes de Información  \n\n")
        }
    ),
    ScreenData(
        "screen6.3",
        "\t Servicios de información indicativa \n\n",
        R.drawable.libro,
        buildAnnotatedString {

            append("\t✓ Novedades en Redes Sociales \n\n" +
                    "\t✓ Información Señal \n\n" +
                    "\t✓ Boletín de Divulgación Científica \n\n" +
                    "\t✓ Bases de datos bibliográficas \n\n" +
                    "\t✓ Intranet\n\n\n")
        }
    ),
    ScreenData(
        "screen6.4",
        "\t Servicios de formación de usuarios \n\n",
        R.drawable.libro,
        buildAnnotatedString {
         append("✓ Visita guiada \n\n" +
                    "✓ Cursos básicos de habilidades en información \n\n\n")
        }
    ),
    ScreenData(
        "screen6.5",
        "\t Servicios de información a la comunidad \n\n",
        R.drawable.libro,
        buildAnnotatedString {
           append("✓ Tablón de Anuncios  \n\n\n")
        }
    ),

            ScreenData(
                "screen6.6",
                "\t Servicios complementarios \n\n",
                R.drawable.libro,
                buildAnnotatedString {
                    append("✓ Sala de lectura   \n\n\n")
                }
            ),
    ScreenData(
        "screen10",
        "\tFondos Documentales",
        R.drawable.fondos,
        buildAnnotatedString {
            append("✓ Actas Capitulares del Ayuntamiento (1690-1907). \n\n")
            append("✓ Registro General de Asociaciones (1886-1968).\n\n")
            append("✓ Audiencia de las Villas (1934-1968).\n\n")
            append("✓ Colección de documentos Ayuntamiento de Santa Clara (1707-1961).\n\n")
            append("✓ Colección de documentos de veteranos de la independencia (1911-1961).\n\n")
            append("✓ Colegio provincial de Arquitectos (1946-1964).\n\n")
            append("✓ Colección de documentos de Ejercito Libertador Cubano (1896-1916).\n\n")
            append("✓ Fondo juzgado de Primera Instancia de Santa Clara (1785-1931).\n\n")
            append("✓ Colección de documentos del General José Braulio Alemán (1890-1951).\n\n")
            append("✓ Colección de documentos Movimiento 26 de julio (1955-1959).\n\n")
            append("✓ Delegación patronal de colonias (1943-1945).\n\n")
            append("✓ Fondo personal García Garófalo (1749-1937). \n\n")
            append("✓ Fondo personal Rafael Díaz Canel (1829-1980).\n\n")
            append("✓ Protocolos Notariales (18451960).\n\n")
            append("✓ Fototeca (1873- 1981).\n\n")
            append("✓ Biblioteca (1800-2001).\n\n")
            append("✓ Hemoroteca  (1881-2001) (Periódico El Villareño, Gacetas Oficiales, Revistas).\n\n")
            append("✓ Gobierno Provincial (1869-1958).\n\n")

        }
    ),
    ScreenData(
        "screen11",
        "\tSala de Consulta",
        R.drawable.lectura2,
        buildAnnotatedString {
            append("Espacio habilitado para que los usuarios accedan y consulten los documentos custodiados por la Institución. Su función principal es facilitar el acceso directo, ordenado y supervisado al patrimonio documental, permitiendo la investigación, el estudio y la consulta de información de valor histórico, administrativo, científico o cultural.\n\n")

        }
    ),
    ScreenData(
        "screen12",
        "\tGrupo Servicios Informativos\n",
        R.drawable.fragmento,
        buildAnnotatedString {
            append("Forma parte de la estructura interna de la Dirección del Archivo Histórico Provincial y tiene la misión de brindar servicios de información científico-técnico a usuarios nacionales y extranjeros a través de los Fondos y Colecciones Documentales que atesora el Archivo Histórico Provincial, alguna de sus funciones son:\n\n\n")
            append("✓\t Capacitación y Superación profesional para trabajadores de los Sistemas de gestión Documental y Archivos del territorio.\n\n")
            append("✓\t Comercializar servicios que por sus funciones así le concierne.\n\n")
            append("✓\t Atender la adecuada organización de los depósitos. \n\n")
            append("✓\t Permitir el acceso a la consulta de los documentos siempre que haya sido aprobada la solicitud del usuario.\n\n")
            append("✓\t Expedir certificaciones y copias certificadas de los documentos que atesora el Archivo Histórico Provincial. \n\n")
        }

    ),
    ScreenData(
        "screen13",
        "\tGrupo de Informatización y Automatización",
        R.drawable.digitalizacion,
        buildAnnotatedString {
            append("Forma parte de la estructura interna de la Dirección del Archivo Histórico Provincial y tiene la misión ejecutar los procesos de Automatización y digitalización de los fondos y colecciones del Archivo Histórico Provincial según corresponda, así como garantizar el tratamiento de la documentación en el formato electrónico, la gestión de la información interna de la institución, el control del uso de las tecnologías de la información del Archivo Histórico Provincial el Archivo Histórico Municipal según corresponda y la seguridad informática.\n\n\n")

        }

    ),
    ScreenData(
        "screen14",
        "\tGrupo Procesos Técnicos",
        R.drawable.librocerrado,
        buildAnnotatedString {
            append(" Forma parte de la estructura interna de la Dirección del Archivo Histórico Provincial y tiene la misión de desarrollar el procesamiento científico técnico de los fondos y colecciones del Archivo Histórico Provincial, según los parámetros, sistemas y normas nacionales e internacionales, alguna de sus funciones son:\n\n\n")
            append("✓\t Ejecutar la elaboración técnica de los expedientes correspondientes a los fondos y colecciones del Archivo Histórico Provincial.\n\n")
            append("✓\t Elaborar instrumentos de descripción para garantizar el acceso a los fondos procesados\n\n")
        }


    ),
    ScreenData(
        "screen15",
        "\tGrupo de Conservación y Restauración",
        R.drawable.restauracion,
        buildAnnotatedString {
            append("Forma parte de la estructura interna de la Dirección del Archivo Histórico Provincial y tiene la misión de desarrollar investigaciónes científicas que conribuyan a la conservación del patrimonio documental del Archivo Histórico Provincial alguna de sus funciones son: \n\n\n")
            append("✓\t Proponer y ejecutar investigaciones científicas en conservación preventiva y curativa de patrimonio documental.\n\n")
            append("✓\t Desarrollar acciones de capacitación y superación profesional para los recursos humanos del Archivo Histórico Provincial y de Archivo Histórico Municipal según corresponda en temas de Conservación Preventiva y acerca del biodeterioro del patrimonio documental.\n\n")
            append("✓\t Brindar asesoramiento a instituciones del territorio sobre las condiciones ambientales y requerimientos de locales para depósitos de archivo, así como de otros aspectos relacionados con la Conservación Preventiva de docuemntos.\n\n")
            append("✓\t Ejecutar acciones para caracterizar y controlar los agentes contaminantes del medio ambiente de los archivos.\n\n")
            append("✓\t Ejecutar el proceso de restauración y encuadernación del patrimonio documental.\n\n")
            append("✓\t Desarrollar acciones de asesoramiento a instituciones sobre aspectos generales de limpieza y restauraciones menores así como de conservación y restauración de documentos, con visitas a su solución.\n\n")


        }


    ),

    ScreenData(
        "screen15.1",
        "\tReconocimientos",
        R.drawable.contacto,
        buildAnnotatedString {
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Otorgados por el Ministerio de Ciencia Tecnología y Medio Ambiente :\n\n")
            }
            append(
                "✓ Por el trabajo sostenido y su contribución al desarrollo del ministerio de ciencia tecnología y medio ambiente en su XX aniversario 23 de abril de 2014 " +
                        "\n\n" +
                        "✓ Por el trabajo sostenido y su aporte en la actividad de ciencia tecnología e innovación en el año 2015, 15 de enero de 2015" +
                        "\n\n" +
                        "✓ Por el día del archivero cubano y su contribución al cuidado de la memoria histórica de nuestra provincia 15 de diciembre de 2016 " +
                        "\n\n" +
                        "✓ Por el trabajo sostenido y su aporte en la actividad de ciencia tecnología e innovación en el año 2017, 18 de enero de 2018 " +
                        "\n\n" +
                        "✓ Por el trabajo sostenido y su aporte en la actividad de ciencia tecnología e innovación en el año 2019 " +
                        "\n\n" +
                        "✓ Por su contribución a la conservación preservación y difusión del patrimonio histórico documental 3 de noviembre de 2020" +
                        "\n\n" +
                        "✓ Por el XXVII aniversario de la creación del ministerio de ciencia tecnología y medio ambiente 21 de abril de 2021" +
                        "\n\n" +
                        "✓ Por la Destacada labor en la Preservación y Difusión del acervo histórico documental de la Nación Cubana 4/11/2021" +
                        "\n\n" +
                        "✓ Con motivo de celebrace el XXVIII Aniversario del Ministerio de Ciencia Tecnología y Medio Ambiente 20/4/2022" +
                        "\n\n" +
                        "✓ Por el XXIX aniversario de creado el Ministerio de Ciencia Tecnología y Medio Ambiente 24/4/2023" +
                        "\n\n" +
                        "✓ Por su destacada labor en la Conservación del patrimonio documental institucional 3/11/2023" +
                        "\n\n" +
                        "✓ Por su compromiso y entrega a favor del desarrollo de la ciencia técnica e innovación a la economía y la sociedad villaclareña 15/1/2025 \n\n\n"
            )

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Otorgados por la Unión de Historiadores de Cuba :\n\n")
            }
            append("✓ Diploma Joaquín Llaverias Martínez por su contribución notable al desarrollo de los Archivos Históricos, de la archivística y del pensamiento y publicaciones de índice, catálogos, y documentos históricos conservados en archivos y de importancia para el desarrollo histórico gráfico\n\n\n")


            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Otorgados por el Archivo Histórico Nacional de Cuba:\n\n")
            }
            append("✓ Por su labor en la Preservación del patrimonio documental cubano 3/11/2013\n\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Otorgados por la Central de Trabajadores de Cuba:\n\n")
            }
            append("✓ héroes del Moncada por haber cumplido los compromisos contraídos en la Emulación socialista 2008\n\n")
            append("✓ héroes del Moncada por haber cumplido los compromisos contraídos en la Emulación socialista 2010\n\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Otorgados por la Asamblea Provincial del Poder Popular:\n\n")
            }
            append("✓ Por el 50 aniversario de su fundación 18/8/2019\n\n\n")
        }
    )
            ,
    ScreenData(
        "screen16",
        "\tContáctanos",
        R.drawable.contacto,
        buildAnnotatedString {
            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Dirección:\n")
            }
            append("Tristá # 131 entre Juan Bruno Zayas y Alemán. Santa Clara, Villa Clara, Cuba. CP 50100\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Teléfono:\n")
            }
            append("42202097\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("Sitio Web:\n")
            }
            append("http://ahpvcl.arnac.cu\n\n")

            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                append("En facebook puede encontrarnos como:\n")
            }
            append("Archivero Villaclareño\n\n")

        }


    )

)