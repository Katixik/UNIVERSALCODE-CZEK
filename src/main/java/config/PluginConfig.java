package config;

import eu.okaeri.configs.OkaeriConfig;
import eu.okaeri.configs.annotation.Comment;
import eu.okaeri.configs.annotation.Header;
import eu.okaeri.platform.core.annotation.Configuration;
import managers.Message;
import managers.MessageType;

import java.util.ArrayList;
import java.util.List;

@Header("")
@Header("Konfiguracja pluginu - UNIVERSALCODE-CZEK")
@Header("Author: Katix")
@Header("Dostępne zmienne: (AMOUNT), (PLAYER), (ID)")
@Configuration(path = "config.yml")
public class PluginConfig extends OkaeriConfig {


    @Comment("Wiadomość do reloada")
    public Message reload = new Message(MessageType.SUBTITLE, "&aOdświeżono konfiguracje");

    @Comment("Wiadomość jak jest błąd przy reloadowaniu")
    public Message bladreload = new Message(MessageType.SUBTITLE, "&cCoś jest nie tak");

    @Comment("Minimalna kwota czeku")
    public double czek_minAmount = 1000;

    @Comment("Maksymalna kwota czeku")
    public double czek_maxAmount = 100000;


    @Comment("Prefix dla ID czeku")
    public String czek_idPrefix = "UniversalCode-";

    @Comment("Wygląd czeku w ekwipunku")
    public String czek_name = "&7Czek na &f(AMOUNT)";
    public int czek_modeldata = 0;
    public List<String> czek_lore = new ArrayList<>() {{
        add(" &8→ &7Kwota do otrzymania: &f(AMOUNT)");
        add(" &8→ &7Stworzony przez: &f(PLAYER)");
        add(" &8→ &7Unikatowe ID: &f(ID)");
        add("");
        add("&aKliknij PPM, aby wypłacić");
    }};

    @Comment("Wiadomość wyświetlana po utworzeniu czeku")
    public Message czek_utworzony = new Message(MessageType.TITLE_SUBTITLE, "&r%new_line%&aPomyślnie wytworzono czek na &f(AMOUNT)$");

    @Comment("Wiadomość wyświetlana po wypłacie czeku")
    public Message czek_wyplacony = new Message(MessageType.TITLE_SUBTITLE, "&r%new_line%&7Na twoje konto dodano &f(AMOUNT)$");


    @Comment("Wiadomość wyświetlana gdy gracz nie ma wystarczająco środków")
    public Message czek_brak_srodkow = new Message(MessageType.CHAT, "&cNie masz wystarczająco pieniędzy aby utworzyć czek!");

    @Comment("Wiadomość wyświetlana gdy gracz probuje utworzyć zbyt wielki czek")
    public Message czek_zbyt_duza_kwota = new Message(MessageType.CHAT, "&cCzek może zostać wytworzyć od &f1000$ &cdo &f100000$!");
}
