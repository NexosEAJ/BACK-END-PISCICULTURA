package br.com.zettasync.Main.config;

import java.util.List;

public final class DadosIniciais {

    private DadosIniciais() {}

    public static final List<String> SETORES = List.of(
            "Salão Principal (Aquários)",
            "Áreas A, B e C (Bettas)",
            "Quarentenário",
            "Área Externa — Tanques de Alvenaria",
            "Área Externa — Caixas-d’água e Plantas Aquáticas"
    );

    public static final List<String> ESPECIES = List.of(
            "Paulistinha véu", "Paulistinha listrada", "Barbo Tinfoil", "Barbo rosado",
            "Lambari", "Tucunaré-tigre / Peixe Jaguar", "Kinguio", "Betta",
            "Auratus azul", "Auratus amarelo", "Auratus albino", "Oscar",
            "Flowerhorn", "Peixe-papagaio (Blood Parrot)",
            "Acará-do-Congo", "Peixe Rafael (cascudo-raphael)", "Tetra-rosa",
            "Goby (identificação a confirmar)", "Guppy", "Molinésia dálmata",
            "Molinésia negra", "Molinésia branca", "Acará-bandeira", "Carpa",
            "Pangasius", "Tilápia", "Cascudo-abacaxi", "Platy",
            "Neocaridina (camarão ornamental)"
    );
}