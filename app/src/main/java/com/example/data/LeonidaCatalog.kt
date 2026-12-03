package com.example.data

import com.example.model.HiddenVehiclePoi
import com.example.model.LeonidaDistrict
import com.example.model.MapPoi
import com.example.model.MissionCategory
import com.example.model.MissionChallengeType
import com.example.model.MissionChoice
import com.example.model.MissionStage
import com.example.model.Rarity
import com.example.model.SideMissionPoi
import com.example.model.VehicleCategory

object LeonidaCatalog {

    val hiddenVehicles: List<HiddenVehiclePoi> = listOf(
        HiddenVehiclePoi(
            id = "veh_cheetah_neon",
            name = "Grotti Cheetah Classic « Vice »",
            manufacturer = "Grotti",
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.81f,
            mapY = 0.50f,
            gpsLabel = "25.781° N · 80.130° W",
            category = VehicleCategory.SUPERCAR,
            rarity = Rarity.LEGENDARY,
            spawnWindow = "22h00 – 04h00",
            estimatedValue = 1850000,
            description = "Édition collector aux néons magenta et sellerie vintage, dissimulée dans un parking souterrain privé sous l'hôtel Ocean Crown.",
            accessHint = "Empruntez la rampe de service derrière les palmiers sur Ocean Drive puis désactivez la barrière magnétique.",
            secretIntel = "Code du volet roulant obtenu via Le Fantôme de Vice Beach : 4-8-2. Aucune alarme ne se déclenche après minuit.",
            speedStat = 96,
            accelStat = 93,
            handlingStat = 89,
            linkedMissionId = "mis_vice_ghost"
        ),
        HiddenVehiclePoi(
            id = "veh_infernus_proto",
            name = "Pegassi Infernus Proto 86",
            manufacturer = "Pegassi",
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.73f,
            mapY = 0.17f,
            gpsLabel = "25.818° N · 80.184° W",
            category = VehicleCategory.SUPERCAR,
            rarity = Rarity.LEGENDARY,
            spawnWindow = "00h00 – 03h30",
            estimatedValue = 2100000,
            description = "Prototype de salon automobile saisi par la fourrière municipale et caché dans un conteneur ventilé du quartier Nord.",
            accessHint = "Montez sur le toit du parking en spirale et sautez vers la cour grillagée entre les deux tours vitrées.",
            secretIntel = "Les caméras du parking Nord coupent pendant 90 secondes juste après la Course Fantôme de Midnight Strip.",
            speedStat = 98,
            accelStat = 95,
            handlingStat = 84,
            linkedMissionId = "mis_midnight_strip"
        ),
        HiddenVehiclePoi(
            id = "veh_gator_airboat",
            name = "Nagasaki Gator X Blindé",
            manufacturer = "Nagasaki",
            district = LeonidaDistrict.GRASSRIVERS,
            mapX = 0.21f,
            mapY = 0.59f,
            gpsLabel = "25.672° N · 80.541° W",
            category = VehicleCategory.BOAT,
            rarity = Rarity.EPIC,
            spawnWindow = "Brume / Aube (05h – 08h)",
            estimatedValue = 420000,
            description = "Hydroglisseur turbocompressé équipé de projecteurs halogènes et d'une coque renforcée pour foncer dans les mangroves.",
            accessHint = "Longez le bras de rivière à l'ouest jusqu'à la cabane sur pilotis envahie de lianes.",
            secretIntel = "Un bidon de nitro marin est planqué sous le ponton en bois, offrant un boost instantané dans les marais.",
            speedStat = 82,
            accelStat = 88,
            handlingStat = 76,
            linkedMissionId = "mis_grassrivers_smug"
        ),
        HiddenVehiclePoi(
            id = "veh_buzzard_noir",
            name = "Nagasaki Buzzard Noir",
            manufacturer = "Nagasaki",
            district = LeonidaDistrict.PORT_GELLHORN,
            mapX = 0.23f,
            mapY = 0.14f,
            gpsLabel = "25.914° N · 80.498° W",
            category = VehicleCategory.AIRCRAFT,
            rarity = Rarity.LEGENDARY,
            spawnWindow = "Permanent (Zone gardée)",
            estimatedValue = 2450000,
            description = "Hélicoptère léger furtif peint en noir mat, stationné sur l'hélisurface d'un cargo désaffecté au terminal Nord.",
            accessHint = "Grimpez sur la grue jaune du quai B3 pour atteindre le pont supérieur sans alerter la patrouille du port.",
            secretIntel = "Badge d'accès du terminal B3 récupérable durant Les Archives de Port Gellhorn : zéro étoile de recherche.",
            speedStat = 91,
            accelStat = 87,
            handlingStat = 94,
            linkedMissionId = "mis_gellhorn_archives"
        ),
        HiddenVehiclePoi(
            id = "veh_toreador_sub",
            name = "Pegassi Toreador Submersible",
            manufacturer = "Pegassi",
            district = LeonidaDistrict.LEONIDA_KEYS,
            mapX = 0.57f,
            mapY = 0.81f,
            gpsLabel = "24.912° N · 80.625° W",
            category = VehicleCategory.SPECIAL,
            rarity = Rarity.LEGENDARY,
            spawnWindow = "Marée basse / Journée",
            estimatedValue = 3650000,
            description = "Coupé amphibie capable de plonger instantanément dans les récifs coralliens avec sonar intégré pour repérer les épaves.",
            accessHint = "Plongez sous la grotte marine du récif central des Keys ; une cale sèche dissimulée abrite le véhicule.",
            secretIntel = "La fréquence sonar 68 MHz (Signal Pirate des Keys) ouvre l'écluse immergée sans forcer le sas.",
            speedStat = 92,
            accelStat = 94,
            handlingStat = 86,
            linkedMissionId = "mis_keys_signal"
        ),
        HiddenVehiclePoi(
            id = "veh_banshee_gt",
            name = "Bravado Banshee Leonida GT",
            manufacturer = "Bravado",
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.63f,
            mapY = 0.37f,
            gpsLabel = "25.774° N · 80.193° W",
            category = VehicleCategory.MUSCLE,
            rarity = Rarity.EPIC,
            spawnWindow = "19h00 – 02h00",
            estimatedValue = 980000,
            description = "Coupé biturbo préparé pour les runs nocturnes sur la chaussée Venetian, carrosserie carbone et échappement titane.",
            accessHint = "Stationnée sous l'échangeur autoroutier derrière un rideau de bâches de chantier près du canal.",
            secretIntel = "Clé transpondeur laissée dans la boîte à gants après votre victoire au Duel sur le Pont Venetian.",
            speedStat = 94,
            accelStat = 90,
            handlingStat = 85,
            linkedMissionId = "mis_venetian_duel"
        ),
        HiddenVehiclePoi(
            id = "veh_seashark_stealth",
            name = "Speedophile Seashark Furtif",
            manufacturer = "Speedophile",
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.77f,
            mapY = 0.39f,
            gpsLabel = "25.792° N · 80.155° W",
            category = VehicleCategory.BOAT,
            rarity = Rarity.RARE,
            spawnWindow = "Permanent",
            estimatedValue = 260000,
            description = "Motomarine silencieuse à propulsion électrique cyan, conçue pour s'approcher des yachts de Starfish Bay sans bruit.",
            accessHint = "Amarrée sous le ponton privé d'une villa abandonnée donnant sur la baie turquoise.",
            secretIntel = "Utilisable comme véhicule d'extraction idéal pour Le Casse du Yacht Starfish.",
            speedStat = 85,
            accelStat = 92,
            handlingStat = 96,
            linkedMissionId = "mis_starfish_yacht"
        ),
        HiddenVehiclePoi(
            id = "veh_sanchez_outlaw",
            name = "Maibatsu Sanchez Outlaw",
            manufacturer = "Maibatsu",
            district = LeonidaDistrict.AMBROSIA,
            mapX = 0.42f,
            mapY = 0.33f,
            gpsLabel = "25.804° N · 80.365° W",
            category = VehicleCategory.OFFROAD,
            rarity = Rarity.RARE,
            spawnWindow = "Permanent",
            estimatedValue = 195000,
            description = "Moto cross modifiée avec suspensions longue course, pneus crampons sable et réservoir endurance pour traverser Ambrosia.",
            accessHint = "Dans une vieille grange en tôle au bout du chemin de terre parallèle à la voie ferrée.",
            secretIntel = "Planque de pièces de rechange signalée par le contact de Livraison Nocturne à Ambrosia.",
            speedStat = 81,
            accelStat = 91,
            handlingStat = 95,
            linkedMissionId = "mis_ambrosia_drop"
        ),
        HiddenVehiclePoi(
            id = "veh_deluxo_wreck",
            name = "Imponte Deluxo « Clé Ouest »",
            manufacturer = "Imponte",
            district = LeonidaDistrict.LEONIDA_KEYS,
            mapX = 0.27f,
            mapY = 0.94f,
            gpsLabel = "24.558° N · 81.779° W",
            category = VehicleCategory.SPECIAL,
            rarity = Rarity.LEGENDARY,
            spawnWindow = "Orage tropical / Nuit",
            estimatedValue = 3200000,
            description = "Coupé portes papillon en acier brossé retrouvé dans un hangar côtier isolé à l'extrême sud de l'archipel.",
            accessHint = "Traversez le dernier pont brisé en bateau ou en hydroglisseur pour atteindre le phare oublié.",
            secretIntel = "Une batterie de secours se trouve dans l'atelier du phare pour réactiver le tableau de bord numérique.",
            speedStat = 88,
            accelStat = 86,
            handlingStat = 90
        ),
        HiddenVehiclePoi(
            id = "veh_patriot_milspec",
            name = "Mammoth Patriot Mil-Spec",
            manufacturer = "Mammoth",
            district = LeonidaDistrict.GRASSRIVERS,
            mapX = 0.36f,
            mapY = 0.56f,
            gpsLabel = "25.701° N · 80.422° W",
            category = VehicleCategory.OFFROAD,
            rarity = Rarity.EPIC,
            spawnWindow = "Permanent",
            estimatedValue = 790000,
            description = "Tout-terrain militaire surélevé avec snorkel d'admission d'air et treuil avant, abandonné près d'un poste d'observation.",
            accessHint = "Suivez les traces de pneus boueuses au nord-est de la tour météo des Grassrivers.",
            secretIntel = "Les vitres pare-balles encaissent parfaitement les barrages routiers jusqu'à 3 étoiles.",
            speedStat = 76,
            accelStat = 79,
            handlingStat = 84
        )
    )

    val sideMissions: List<SideMissionPoi> = listOf(
        SideMissionPoi(
            id = "mis_vice_ghost",
            title = "Le Fantôme de Vice Beach",
            codename = "OP-NEON-01",
            contactName = "Elena « Mirage » Vargas",
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.84f,
            mapY = 0.25f,
            gpsLabel = "25.809° N · 80.123° W",
            category = MissionCategory.INVESTIGATION,
            difficulty = 3,
            baseRewardCash = 65000,
            reputationReward = 350,
            summary = "Un pilote inconnu sème la police chaque minuit sur la promenade de Vice Beach. Remontez sa trace jusqu'à son garage souterrain.",
            triggerCondition = "Rendez-vous près de l'enseigne néon du Starlight Motel après 21h.",
            linkedVehicleId = "veh_cheetah_neon",
            stages = listOf(
                MissionStage(
                    stageNumber = 1,
                    title = "Interception radio sur Ocean Drive",
                    locationHint = "Toit du Starlight Motel",
                    briefing = "Le Fantôme utilise une fréquence cryptée pour écouter les patrouilles du VCPD. Calez votre scanner sur le canal 72 MHz avant son passage.",
                    challengeType = MissionChallengeType.SIGNAL_TUNER,
                    challengePrompt = "Réglez le syntoniseur radio sur 72 MHz (±4 MHz) pour capter son itinéraire.",
                    challengeTargetValue = 72,
                    choices = listOf(
                        MissionChoice(
                            id = "c1_stealth",
                            label = "Suivre son signal à distance en mode furtif",
                            approachTag = "Discrétion",
                            riskLabel = "Risque faible",
                            outcomeText = "Vous relevez son trajet vers le sous-sol d'Ocean Crown sans vous faire repérer.",
                            heatDelta = 0,
                            stealthDelta = 5,
                            bonusCash = 8000
                        ),
                        MissionChoice(
                            id = "c1_fast",
                            label = "Couper par la plage pour l'intercepter en direct",
                            approachTag = "Vitesse",
                            riskLabel = "Risque élevé",
                            outcomeText = "Spectaculaire poursuite sur le sable ! Vous repérez sa plaque, mais une patrouille vous prend en chasse.",
                            heatDelta = 2,
                            stealthDelta = -20,
                            bonusCash = 18000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 2,
                    title = "Infiltration du garage Ocean Crown",
                    locationHint = "Sous-sol niveau -2",
                    briefing = "La grille blindée est protégée par un digicode à rotation rapide. Le Fantôme a laissé des indices sur son boîtier de diagnostic.",
                    challengeType = MissionChallengeType.CODE_MATRIX,
                    challengePrompt = "Activez la séquence d'override : sélectionnez 3 modules dont la somme fait 14 (ex : 4 + 8 + 2).",
                    challengeTargetValue = 14,
                    choices = listOf(
                        MissionChoice(
                            id = "c2_hack",
                            label = "Copier la clé du transpondeur sans toucher à la voiture",
                            approachTag = "Piratage",
                            riskLabel = "Risque modéré",
                            outcomeText = "Clé clonée proprement. Vous obtenez aussi la localisation permanente de la Cheetah Classic.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 12000
                        ),
                        MissionChoice(
                            id = "c2_confront",
                            label = "Négocier un pacte face au Fantôme",
                            approachTag = "Négociation",
                            riskLabel = "Risque modéré",
                            outcomeText = "Impressionné par votre sang-froid, le pilote vous cède un double des clés contre votre silence.",
                            heatDelta = 1,
                            stealthDelta = -5,
                            bonusCash = 15000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 3,
                    title = "Sortie de zone vers le nord",
                    locationHint = "Promenade des Palmiers",
                    briefing = "Les sirènes résonnent au bout du boulevard. Choisissez votre angle d'exfiltration pour boucler le contrat.",
                    choices = listOf(
                        MissionChoice(
                            id = "c3_alley",
                            label = "Passer par les ruelles art-déco tous feux éteints",
                            approachTag = "Discrétion",
                            riskLabel = "Risque faible",
                            outcomeText = "Sortie chirurgicale. Mirage valide le virement et débloque le dossier complet de la Cheetah Classic.",
                            heatDelta = -1,
                            stealthDelta = 10,
                            bonusCash = 10000
                        ),
                        MissionChoice(
                            id = "c3_sprint",
                            label = "Plein gaz sur la chaussée côtière",
                            approachTag = "Audace",
                            riskLabel = "Risque élevé",
                            outcomeText = "Vous semez les intercepteurs au dernier virage sous les flashs des néons. Bonus de style crédité !",
                            heatDelta = 1,
                            stealthDelta = -15,
                            bonusCash = 22000
                        )
                    )
                )
            )
        ),
        SideMissionPoi(
            id = "mis_starfish_yacht",
            title = "Le Casse du Yacht Starfish",
            codename = "OP-MARINA-02",
            contactName = "Marco « Dockside » Bell",
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.72f,
            mapY = 0.53f,
            gpsLabel = "25.764° N · 80.171° W",
            category = MissionCategory.HEIST,
            difficulty = 4,
            baseRewardCash = 110000,
            reputationReward = 500,
            summary = "Un milliardaire corrompu conserve des disques chiffrés à bord de son méga-yacht ancré dans Starfish Bay.",
            triggerCondition = "Parlez à Marco sur le ponton sud de la marina.",
            linkedVehicleId = "veh_seashark_stealth",
            stages = listOf(
                MissionStage(
                    stageNumber = 1,
                    title = "Approche nautique dans la baie",
                    locationHint = "Chenal de Starfish Bay",
                    briefing = "Deux projecteurs balaient la poupe du yacht. Synchronisez votre approche au creux du balayage radar.",
                    challengeType = MissionChallengeType.STEALTH_PULSE,
                    challengePrompt = "Déclenchez l'abordage lorsque le curseur radar traverse la zone verte centrale.",
                    challengeTargetValue = 50,
                    choices = listOf(
                        MissionChoice(
                            id = "sy_1a",
                            label = "Approche silencieuse en Seashark électrique",
                            approachTag = "Discrétion",
                            riskLabel = "Risque faible",
                            outcomeText = "Vous accostez sous la plateforme arrière sans éveiller le moindre garde.",
                            heatDelta = 0,
                            stealthDelta = 5,
                            bonusCash = 12000
                        ),
                        MissionChoice(
                            id = "sy_1b",
                            label = "Se faire passer pour un invité VIP en tenue de soirée",
                            approachTag = "Infiltration",
                            riskLabel = "Risque modéré",
                            outcomeText = "Le vigile doute un instant puis vous laisse monter. Accès direct au pont supérieur !",
                            heatDelta = 1,
                            stealthDelta = -10,
                            bonusCash = 20000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 2,
                    title = "Coffre du salon panoramique",
                    locationHint = "Cabine du Capitaine",
                    briefing = "Le coffre biométrique est relié à la passerelle. Court-circuitez sa ligne de données avant la relève.",
                    challengeType = MissionChallengeType.SIGNAL_TUNER,
                    challengePrompt = "Accordez le brouilleur sur 38 MHz (±4 MHz) pour neutraliser la serrure.",
                    challengeTargetValue = 38,
                    choices = listOf(
                        MissionChoice(
                            id = "sy_2a",
                            label = "Ne prendre que les disques chiffrés",
                            approachTag = "Précision",
                            riskLabel = "Risque faible",
                            outcomeText = "Travail net et sans bavure. L'alarme reste muette.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 15000
                        ),
                        MissionChoice(
                            id = "sy_2b",
                            label = "Rafler aussi les montres de luxe du coffre",
                            approachTag = "Cupidité",
                            riskLabel = "Risque élevé",
                            outcomeText = "Un capteur de poids se déclenche ! Butin doublé, mais les gardes convergent vers la cabine.",
                            heatDelta = 2,
                            stealthDelta = -25,
                            bonusCash = 35000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 3,
                    title = "Fuite vers la marina",
                    locationHint = "Baie de Vice City",
                    briefing = "Les vedettes de sécurité larguent les amarres. Rejoignez le point de chute de Marco.",
                    choices = listOf(
                        MissionChoice(
                            id = "sy_3a",
                            label = "Plonger dans les eaux peu profondes près des piliers du pont",
                            approachTag = "Esquive",
                            riskLabel = "Risque faible",
                            outcomeText = "Les vedettes ne peuvent pas suivre dans le haut-fond. Contrat accompli avec brio !",
                            heatDelta = -1,
                            stealthDelta = 5,
                            bonusCash = 14000
                        ),
                        MissionChoice(
                            id = "sy_3b",
                            label = "Détourner le hors-bord de luxe du yacht",
                            approachTag = "Force brute",
                            riskLabel = "Risque élevé",
                            outcomeText = "Vous fendez les vagues à pleine puissance sous les projecteurs. Marco double votre prime !",
                            heatDelta = 1,
                            stealthDelta = -15,
                            bonusCash = 28000
                        )
                    )
                )
            )
        ),
        SideMissionPoi(
            id = "mis_grassrivers_smug",
            title = "Contrebande dans les Grassrivers",
            codename = "OP-BAYOU-03",
            contactName = "Caleb « Bayou » Mercer",
            district = LeonidaDistrict.GRASSRIVERS,
            mapX = 0.14f,
            mapY = 0.48f,
            gpsLabel = "25.724° N · 80.588° W",
            category = MissionCategory.SMUGGLING,
            difficulty = 3,
            baseRewardCash = 78000,
            reputationReward = 380,
            summary = "Un largage aérien s'est égaré au cœur des mangroves. Récupérez les caisses étanches avant les mercenaires rivaux.",
            triggerCondition = "Rejoignez le ponton de Caleb à l'entrée ouest des marais.",
            linkedVehicleId = "veh_gator_airboat",
            stages = listOf(
                MissionStage(
                    stageNumber = 1,
                    title = "Balise perdue dans la brume",
                    locationHint = "Chenal des Cyprès",
                    briefing = "La balise satellite des caisses émet faiblement à travers la canopée humide. Localisez sa porteuse.",
                    challengeType = MissionChallengeType.SIGNAL_TUNER,
                    challengePrompt = "Calibrez le récepteur sur 58 MHz (±4 MHz) pour trianguler les caisses.",
                    challengeTargetValue = 58,
                    choices = listOf(
                        MissionChoice(
                            id = "gr_1a",
                            label = "Emprunter les passages étroits de mangrove",
                            approachTag = "Navigation",
                            riskLabel = "Risque faible",
                            outcomeText = "Vous contournez le barrage rival et arrivez premier sur le largage.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 10000
                        ),
                        MissionChoice(
                            id = "gr_1b",
                            label = "Foncer plein gaz dans le canal principal",
                            approachTag = "Audace",
                            riskLabel = "Risque élevé",
                            outcomeText = "Le rugissement du moteur attire deux hydroglisseurs rivaux, mais vous gagnez un temps précieux.",
                            heatDelta = 2,
                            stealthDelta = -20,
                            bonusCash = 18000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 2,
                    title = "Récupération sur l'îlot immergé",
                    locationHint = "Épave du cargo fluvial",
                    briefing = "Les caisses sont arrimées sous un filet de camouflage. Des drones thermiques survolent la zone.",
                    challengeType = MissionChallengeType.STEALTH_PULSE,
                    challengePrompt = "Coupez les sangles dans la fenêtre verte entre deux passages du drone.",
                    challengeTargetValue = 50,
                    choices = listOf(
                        MissionChoice(
                            id = "gr_2a",
                            label = "Charger toutes les caisses et poser un leurre thermique",
                            approachTag = "Tactique",
                            riskLabel = "Risque faible",
                            outcomeText = "Les drones mordent à l'hameçon. Caleb note la cachette de son Gator X Blindé sur votre GPS !",
                            heatDelta = 0,
                            stealthDelta = 5,
                            bonusCash = 16000
                        ),
                        MissionChoice(
                            id = "gr_2b",
                            label = "Abattre le drone et filer immédiatement",
                            approachTag = "Force brute",
                            riskLabel = "Risque élevé",
                            outcomeText = "Drone neutralisé, mais l'alerte générale est lancée dans le marais.",
                            heatDelta = 2,
                            stealthDelta = -25,
                            bonusCash = 24000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 3,
                    title = "Livraison à la cabane sur pilotis",
                    locationHint = "Sud Grassrivers",
                    briefing = "La sortie du bayou est étroite. Décidez comment semer les poursuivants avant le lever du jour.",
                    choices = listOf(
                        MissionChoice(
                            id = "gr_3a",
                            label = "Couper le moteur et dériver sous les racines",
                            approachTag = "Discrétion",
                            riskLabel = "Risque faible",
                            outcomeText = "Les patrouilles passent à dix mètres sans vous voir. Livraison intacte !",
                            heatDelta = -1,
                            stealthDelta = 10,
                            bonusCash = 12000
                        ),
                        MissionChoice(
                            id = "gr_3b",
                            label = "Sauter la digue avec le boost nitro",
                            approachTag = "Spectacle",
                            riskLabel = "Risque modéré",
                            outcomeText = "Atterrissage parfait dans le bassin de Caleb. Réputation au sommet dans les Grassrivers !",
                            heatDelta = 1,
                            stealthDelta = -10,
                            bonusCash = 20000
                        )
                    )
                )
            )
        ),
        SideMissionPoi(
            id = "mis_gellhorn_archives",
            title = "Les Archives de Port Gellhorn",
            codename = "OP-DOCKS-04",
            contactName = "Sasha « Cipher » Novak",
            district = LeonidaDistrict.PORT_GELLHORN,
            mapX = 0.18f,
            mapY = 0.19f,
            gpsLabel = "25.896° N · 80.524° W",
            category = MissionCategory.SABOTAGE,
            difficulty = 4,
            baseRewardCash = 95000,
            reputationReward = 440,
            summary = "Effacez des manifestes de cargaison compromettants dans la tour de contrôle du port industriel avant l'inspection fédérale.",
            triggerCondition = "Connectez-vous au terminal caché près du motel Sunset Strip à Port Gellhorn.",
            linkedVehicleId = "veh_buzzard_noir",
            stages = listOf(
                MissionStage(
                    stageNumber = 1,
                    title = "Accès au terminal conteneurs B3",
                    locationHint = "Portique de sécurité Nord",
                    briefing = "Le terminal est bouclé par une porte électronique triple verrou. Déchiffrez la matrice d'accès.",
                    challengeType = MissionChallengeType.CODE_MATRIX,
                    challengePrompt = "Déverrouillez la grille : choisissez 3 jetons dont la somme exacte vaut 15.",
                    challengeTargetValue = 15,
                    choices = listOf(
                        MissionChoice(
                            id = "pg_1a",
                            label = "Emprunter les passerelles en hauteur",
                            approachTag = "Discrétion",
                            riskLabel = "Risque faible",
                            outcomeText = "Vue imprenable sur le port et accès direct au serveur de la tour.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 12000
                        ),
                        MissionChoice(
                            id = "pg_1b",
                            label = "Provoquer une coupure sur le transformateur du quai",
                            approachTag = "Sabotage",
                            riskLabel = "Risque modéré",
                            outcomeText = "Le quai plonge dans le noir ! Les gardes se dispersent, créant une brèche immédiate.",
                            heatDelta = 1,
                            stealthDelta = -10,
                            bonusCash = 18000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 2,
                    title = "Purge des manifestes douaniers",
                    locationHint = "Salle serveur de la Tour",
                    briefing = "Le serveur principal sauvegarde une copie vers un satellite chaque 10 secondes. Bloquez l'envoi au bon moment.",
                    challengeType = MissionChallengeType.STEALTH_PULSE,
                    challengePrompt = "Injectez le virus de purge lorsque l'impulsion atteint la fenêtre verte.",
                    challengeTargetValue = 50,
                    choices = listOf(
                        MissionChoice(
                            id = "pg_2a",
                            label = "Effacer uniquement les dossiers ciblés par Sasha",
                            approachTag = "Précision",
                            riskLabel = "Risque faible",
                            outcomeText = "Effacement indétectable. Vous récupérez aussi le badge d'accès de l'hélisurface du Buzzard Noir.",
                            heatDelta = 0,
                            stealthDelta = 5,
                            bonusCash = 14000
                        ),
                        MissionChoice(
                            id = "pg_2b",
                            label = "Vendre les dossiers annexes sur le réseau noir",
                            approachTag = "Opportuniste",
                            riskLabel = "Risque élevé",
                            outcomeText = "Transfert colossal ! Le pare-feu déclenche une alerte portuaire de niveau 2.",
                            heatDelta = 2,
                            stealthDelta = -20,
                            bonusCash = 32000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 3,
                    title = "Évacuation du terminal",
                    locationHint = "Hélisurface & Quai B3",
                    briefing = "Les grilles du port commencent à se refermer. Choisissez votre voie de sortie.",
                    choices = listOf(
                        MissionChoice(
                            id = "pg_3a",
                            label = "Sortir en convoi camouflé dans un camion frigorifique",
                            approachTag = "Discrétion",
                            riskLabel = "Risque faible",
                            outcomeText = "Vous passez le barrage sans contrôle. Sasha vous transfère la prime complète.",
                            heatDelta = -1,
                            stealthDelta = 10,
                            bonusCash = 10000
                        ),
                        MissionChoice(
                            id = "pg_3b",
                            label = "Décoller depuis le cargo en rase-mottes",
                            approachTag = "Aérien",
                            riskLabel = "Risque modéré",
                            outcomeText = "Décollage spectaculaire au-dessus des grues de Port Gellhorn !",
                            heatDelta = 1,
                            stealthDelta = -10,
                            bonusCash = 22000
                        )
                    )
                )
            )
        ),
        SideMissionPoi(
            id = "mis_keys_signal",
            title = "Signal Pirate des Leonida Keys",
            codename = "OP-REEF-05",
            contactName = "Capitaine Mateo Cruz",
            district = LeonidaDistrict.LEONIDA_KEYS,
            mapX = 0.70f,
            mapY = 0.69f,
            gpsLabel = "25.041° N · 80.449° W",
            category = MissionCategory.RESCUE,
            difficulty = 3,
            baseRewardCash = 84000,
            reputationReward = 410,
            summary = "Un plongeur archéologue est bloqué sur un îlot des Keys après avoir capté un signal sonar militaire sous le récif.",
            triggerCondition = "Captez l'appel de détresse près du pont supérieur des Keys.",
            linkedVehicleId = "veh_toreador_sub",
            stages = listOf(
                MissionStage(
                    stageNumber = 1,
                    title = "Triangulation du signal sous-marin",
                    locationHint = "Phare de Coral Key",
                    briefing = "La houle brouille la balise de secours. Syntonisez le sonar sur 68 MHz pour repérer la grotte immergée.",
                    challengeType = MissionChallengeType.SIGNAL_TUNER,
                    challengePrompt = "Ajustez le sonar côtier sur 68 MHz (±4 MHz).",
                    challengeTargetValue = 68,
                    choices = listOf(
                        MissionChoice(
                            id = "lk_1a",
                            label = "Approcher en plongée libre par le récif sud",
                            approachTag = "Discrétion",
                            riskLabel = "Risque faible",
                            outcomeText = "Vous découvrez une écluse secrète abritant un véhicule amphibie légendaire.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 12000
                        ),
                        MissionChoice(
                            id = "lk_1b",
                            label = "Brouiller la patrouille garde-côte pour passer en vedette",
                            approachTag = "Audace",
                            riskLabel = "Risque modéré",
                            outcomeText = "Passage éclair ! Vous gagnez du temps mais attirez un hélicoptère de reconnaissance.",
                            heatDelta = 1,
                            stealthDelta = -15,
                            bonusCash = 18000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 2,
                    title = "Ouverture du sas de la grotte",
                    locationHint = "Cale sèche submergée",
                    briefing = "Le plongeur est réfugié derrière une vanne pressurisée bloquée. Calculez la combinaison d'équilibrage.",
                    challengeType = MissionChallengeType.CODE_MATRIX,
                    challengePrompt = "Équilibrez les valves : sélectionnez 3 modules totalisant 12.",
                    challengeTargetValue = 12,
                    choices = listOf(
                        MissionChoice(
                            id = "lk_2a",
                            label = "Exfiltrer le plongeur et copier les coordonnées du Toreador",
                            approachTag = "Sauvetage",
                            riskLabel = "Risque faible",
                            outcomeText = "Le plongeur est sain et sauf et vous remet la clé sonar du Toreador Submersible !",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 15000
                        ),
                        MissionChoice(
                            id = "lk_2b",
                            label = "Récupérer aussi le coffre d'artefacts engloutis",
                            approachTag = "Chasse au trésor",
                            riskLabel = "Risque élevé",
                            outcomeText = "Trésor sécurisé ! Le poids supplémentaire ralentit légèrement la remontée.",
                            heatDelta = 1,
                            stealthDelta = -15,
                            bonusCash = 26000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 3,
                    title = "Retour vers l'archipel",
                    locationHint = "Chaussée des Keys",
                    briefing = "Les courants se renforcent sous le pont des Keys. Ramenez Mateo au port.",
                    choices = listOf(
                        MissionChoice(
                            id = "lk_3a",
                            label = "Suivre les eaux calmes côté lagon",
                            approachTag = "Maîtrise",
                            riskLabel = "Risque faible",
                            outcomeText = "Accostage impeccable sous le coucher de soleil tropical. Mission réussie !",
                            heatDelta = -1,
                            stealthDelta = 5,
                            bonusCash = 10000
                        ),
                        MissionChoice(
                            id = "lk_3b",
                            label = "Passer sous l'arche centrale à plein régime",
                            approachTag = "Vitesse",
                            riskLabel = "Risque modéré",
                            outcomeText = "Vague parfaite ! Mateo célèbre votre exploit avec une généreuse prime.",
                            heatDelta = 0,
                            stealthDelta = -5,
                            bonusCash = 18000
                        )
                    )
                )
            )
        ),
        SideMissionPoi(
            id = "mis_venetian_duel",
            title = "Duel sur le Pont Venetian",
            codename = "OP-TURBO-06",
            contactName = "Kira « Apex » Tanaka",
            district = LeonidaDistrict.VICE_BEACH,
            mapX = 0.82f,
            mapY = 0.41f,
            gpsLabel = "25.790° N · 80.146° W",
            category = MissionCategory.STREET_RACE,
            difficulty = 4,
            baseRewardCash = 88000,
            reputationReward = 460,
            summary = "Le club de drift de Vice organise un affrontement clandestin en 1 contre 1 traversant les ponts reliant Vice Beach à Downtown.",
            triggerCondition = "Défiez Kira sur le terre-plein du pont Venetian entre 20h et 03h.",
            linkedVehicleId = "veh_banshee_gt",
            stages = listOf(
                MissionStage(
                    stageNumber = 1,
                    title = "Départ lancé au péage",
                    locationHint = "Entrée Est du Pont Venetian",
                    briefing = "Votre adversaire possède un launch-control réglé au millimètre. Relâchez l'embrayage dans la zone optimale.",
                    challengeType = MissionChallengeType.STEALTH_PULSE,
                    challengePrompt = "Déclenchez le départ turbo lorsque le compte-tours traverse la zone verte.",
                    challengeTargetValue = 50,
                    choices = listOf(
                        MissionChoice(
                            id = "vd_1a",
                            label = "Prendre l'aspiration puis dépasser à la corde",
                            approachTag = "Trajectoire",
                            riskLabel = "Risque faible",
                            outcomeText = "Dépassement millimétré ! Vous prenez la tête avant le pont levant.",
                            heatDelta = 0,
                            stealthDelta = 5,
                            bonusCash = 12000
                        ),
                        MissionChoice(
                            id = "vd_1b",
                            label = "Activer la nitro dès la ligne droite",
                            approachTag = "Vitesse pure",
                            riskLabel = "Risque élevé",
                            outcomeText = "Pointe à 310 km/h ! Un radar autoroutier flashe votre plaque et alerte le VCPD.",
                            heatDelta = 2,
                            stealthDelta = -20,
                            bonusCash = 24000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 2,
                    title = "Chicane du chantier Downtown",
                    locationHint = "Sortie Ouest du pont",
                    briefing = "Deux voies sont barrées par des plots lumineux. Choisissez votre ligne sans perdre de vitesse.",
                    choices = listOf(
                        MissionChoice(
                            id = "vd_2a",
                            label = "Drift contrôlé sur la bretelle intérieure",
                            approachTag = "Technique",
                            riskLabel = "Risque modéré",
                            outcomeText = "Les pneus fument, la foule hurle : vous creusez un écart décisif.",
                            heatDelta = 0,
                            stealthDelta = 5,
                            bonusCash = 15000
                        ),
                        MissionChoice(
                            id = "vd_2b",
                            label = "Sauter la rampe de chantier au-dessus du canal",
                            approachTag = "Cascade",
                            riskLabel = "Risque élevé",
                            outcomeText = "Saut légendaire filmé par toute la ville ! Bonus viral immédiat.",
                            heatDelta = 1,
                            stealthDelta = -15,
                            bonusCash = 28000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 3,
                    title = "Ligne d'arrivée sous l'échangeur",
                    locationHint = "Sous-échangeur Downtown",
                    briefing = "Kira tente une ultime remontée dans les 500 derniers mètres. Bouclez la course proprement.",
                    choices = listOf(
                        MissionChoice(
                            id = "vd_3a",
                            label = "Verrouiller l'intérieur du dernier virage",
                            approachTag = "Maîtrise",
                            riskLabel = "Risque faible",
                            outcomeText = "Victoire incontestable ! Kira vous confie l'emplacement exact de la Banshee Leonida GT.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 16000
                        ),
                        MissionChoice(
                            id = "vd_3b",
                            label = "Doubler la mise sur le dernier sprint",
                            approachTag = "Pari risqué",
                            riskLabel = "Risque élevé",
                            outcomeText = "Vous franchissez la ligne d'un pare-chocs ! Cagnotte doublée.",
                            heatDelta = 1,
                            stealthDelta = -10,
                            bonusCash = 30000
                        )
                    )
                )
            )
        ),
        SideMissionPoi(
            id = "mis_ambrosia_drop",
            title = "Livraison Nocturne à Ambrosia",
            codename = "OP-HIGHWAY-07",
            contactName = "Ray « Wrench » Morales",
            district = LeonidaDistrict.AMBROSIA,
            mapX = 0.47f,
            mapY = 0.27f,
            gpsLabel = "25.829° N · 80.322° W",
            category = MissionCategory.SMUGGLING,
            difficulty = 2,
            baseRewardCash = 54000,
            reputationReward = 290,
            summary = "Escortez des pièces mécaniques rares à travers les routes secondaires d'Ambrosia en évitant les barrages des bikers locaux.",
            triggerCondition = "Retrouvez Ray à la station-service abandonnée d'Ambrosia.",
            linkedVehicleId = "veh_sanchez_outlaw",
            stages = listOf(
                MissionStage(
                    stageNumber = 1,
                    title = "Repérage des barrages routiers",
                    locationHint = "Carrefour de la Route 27",
                    briefing = "Les bikers communiquent par talkie-walkie sur la bande courte. Écoutez leurs positions avant de démarrer.",
                    challengeType = MissionChallengeType.SIGNAL_TUNER,
                    challengePrompt = "Calez la radio CB sur 44 MHz (±4 MHz) pour cartographier les barrages.",
                    challengeTargetValue = 44,
                    choices = listOf(
                        MissionChoice(
                            id = "am_1a",
                            label = "Emprunter les pistes de terre longeant la voie ferrée",
                            approachTag = "Tout-terrain",
                            riskLabel = "Risque faible",
                            outcomeText = "Aucun barrage en vue ! Vous progressez vite à travers les vergers d'Ambrosia.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 8000
                        ),
                        MissionChoice(
                            id = "am_1b",
                            label = "Forcer le péage de la nationale",
                            approachTag = "Force brute",
                            riskLabel = "Risque élevé",
                            outcomeText = "Barrage brisé ! Trois motos vous poursuivent sur deux kilomètres.",
                            heatDelta = 1,
                            stealthDelta = -20,
                            bonusCash = 15000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 2,
                    title = "Échange à la grange métallique",
                    locationHint = "Grange Est d'Ambrosia",
                    briefing = "La porte de la grange exige le code de livraison convenu avec Ray.",
                    challengeType = MissionChallengeType.CODE_MATRIX,
                    challengePrompt = "Validez le manifeste : choisissez 3 modules totalisant 11.",
                    challengeTargetValue = 11,
                    choices = listOf(
                        MissionChoice(
                            id = "am_2a",
                            label = "Décharger rapidement et inspecter la Sanchez Outlaw",
                            approachTag = "Efficacité",
                            riskLabel = "Risque faible",
                            outcomeText = "Ray est ravi et marque la planque de la Sanchez Outlaw sur votre carte !",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 10000
                        ),
                        MissionChoice(
                            id = "am_2b",
                            label = "Exiger une prime de risque supplémentaire",
                            approachTag = "Négociation",
                            riskLabel = "Risque modéré",
                            outcomeText = "Ray grimace mais accepte de rallonger la facture en cash.",
                            heatDelta = 0,
                            stealthDelta = -5,
                            bonusCash = 16000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 3,
                    title = "Disparition vers le sud",
                    locationHint = "Sortie Ambrosia",
                    briefing = "Les gyrophares apparaissent au loin sur la départementale. Rentrez sans bruit.",
                    choices = listOf(
                        MissionChoice(
                            id = "am_3a",
                            label = "Couper par le bosquet d'orangers",
                            approachTag = "Discrétion",
                            riskLabel = "Risque faible",
                            outcomeText = "Livraison conclue sans aucune trace. Prime intégrale reçue !",
                            heatDelta = -1,
                            stealthDelta = 5,
                            bonusCash = 8000
                        ),
                        MissionChoice(
                            id = "am_3b",
                            label = "Rouler plein phare sur l'autoroute vers Vice",
                            approachTag = "Vitesse",
                            riskLabel = "Risque modéré",
                            outcomeText = "Vous rentrez en un temps record sous les néons de la ville !",
                            heatDelta = 1,
                            stealthDelta = -10,
                            bonusCash = 14000
                        )
                    )
                )
            )
        ),
        SideMissionPoi(
            id = "mis_midnight_strip",
            title = "Course Fantôme de Midnight Strip",
            codename = "OP-APEX-08",
            contactName = "DJ Solis",
            district = LeonidaDistrict.DOWNTOWN_VICE,
            mapX = 0.61f,
            mapY = 0.49f,
            gpsLabel = "25.768° N · 80.205° W",
            category = MissionCategory.STREET_RACE,
            difficulty = 5,
            baseRewardCash = 135000,
            reputationReward = 600,
            summary = "L'épreuve reine de l'underground de Vice City : un sprint nocturne à travers 12 avenues éclairées au néon, sans GPS officiel.",
            triggerCondition = "Présentez-vous devant le club Eclipse à Downtown après minuit.",
            linkedVehicleId = "veh_infernus_proto",
            stages = listOf(
                MissionStage(
                    stageNumber = 1,
                    title = "Synchronisation des feux verts",
                    locationHint = "Boulevard Eclipse",
                    briefing = "DJ Solis pirate les feux de circulation pour libérer le couloir central. Validez le timing d'impulsion.",
                    challengeType = MissionChallengeType.STEALTH_PULSE,
                    challengePrompt = "Déclenchez la vague verte lorsque le curseur est au centre.",
                    challengeTargetValue = 50,
                    choices = listOf(
                        MissionChoice(
                            id = "ms_1a",
                            label = "Garder une trajectoire propre entre les taxis",
                            approachTag = "Précision",
                            riskLabel = "Risque modéré",
                            outcomeText = "Rythme parfait ! Vous passez les trois premiers secteurs sans égratignure.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 15000
                        ),
                        MissionChoice(
                            id = "ms_1b",
                            label = "Tenter le raccourci par le tunnel du métro",
                            approachTag = "Audace",
                            riskLabel = "Risque élevé",
                            outcomeText = "Vous surgissez devant le peloton à la sortie du tunnel ! La police enclenche l'alerte.",
                            heatDelta = 2,
                            stealthDelta = -20,
                            bonusCash = 30000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 2,
                    title = "Brouillage des caméras du quartier Nord",
                    locationHint = "Quartier Financier Nord",
                    briefing = "Pour protéger votre plaque et accéder au parking du prototype Infernus, brouillez le relais central.",
                    challengeType = MissionChallengeType.CODE_MATRIX,
                    challengePrompt = "Surchargez le relais : sélectionnez 3 modules dont la somme vaut 16.",
                    challengeTargetValue = 16,
                    choices = listOf(
                        MissionChoice(
                            id = "ms_2a",
                            label = "Couper les caméras du parking en spirale pour 90 secondes",
                            approachTag = "Piratage",
                            riskLabel = "Risque faible",
                            outcomeText = "Relais aveuglé ! Vous débloquez la fenêtre secrète du Pegassi Infernus Proto 86.",
                            heatDelta = -1,
                            stealthDelta = 10,
                            bonusCash = 20000
                        ),
                        MissionChoice(
                            id = "ms_2b",
                            label = "Dévier les patrouilles vers le port industriel",
                            approachTag = "Diversion",
                            riskLabel = "Risque modéré",
                            outcomeText = "Toutes les unités filent à l'ouest : l'avenue est totalement libre !",
                            heatDelta = -1,
                            stealthDelta = 5,
                            bonusCash = 25000
                        )
                    )
                ),
                MissionStage(
                    stageNumber = 3,
                    title = "Sprint final sur Midnight Strip",
                    locationHint = "Avenue des Néons",
                    briefing = "Plus que 800 mètres devant le club Eclipse. Les drones de presse éclairent l'asphalte détrempé.",
                    choices = listOf(
                        MissionChoice(
                            id = "ms_3a",
                            label = "Contrôler l'adhérence sur la chaussée mouillée",
                            approachTag = "Maîtrise",
                            riskLabel = "Risque faible",
                            outcomeText = "Victoire magistrale ! Vous devenez une légende de l'underground de Vice City.",
                            heatDelta = 0,
                            stealthDelta = 10,
                            bonusCash = 20000
                        ),
                        MissionChoice(
                            id = "ms_3b",
                            label = "Tout lâcher en drift final devant la foule",
                            approachTag = "Légende",
                            riskLabel = "Risque élevé",
                            outcomeText = "Passage de ligne en travers à 260 km/h ! DJ Solis explose la prime de victoire !",
                            heatDelta = 1,
                            stealthDelta = -10,
                            bonusCash = 40000
                        )
                    )
                )
            )
        )
    )

    val allPins: List<MapPoi> by lazy {
        hiddenVehicles.map { MapPoi.VehiclePin(it) } + sideMissions.map { MapPoi.MissionPin(it) }
    }

    fun findVehicle(id: String): HiddenVehiclePoi? = hiddenVehicles.find { it.id == id }

    fun findMission(id: String): SideMissionPoi? = sideMissions.find { it.id == id }

    fun findPin(id: String): MapPoi? = allPins.find { it.id == id }

    fun rankForReputation(rep: Int): String = when {
        rep >= 2500 -> "Légende de Leonida"
        rep >= 1500 -> "Parrain de Vice"
        rep >= 800 -> "Initié des Néons"
        rep >= 300 -> "Éclaireur Urbain"
        else -> "Nouveau à Vice City"
    }
}
