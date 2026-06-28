package pulse.modules.visuals;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.ModeSetting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Particles", b = "РЎРѕР·РґР°С‘С‚ С‡Р°СЃС‚РёС†С‹ РїСЂРё РІС‹РїРѕР»РЅРµРЅРёРё СѓСЃР»РѕРІРёР№", c = ModuleCategory.VISUALS)
public class Particles extends ClientModule {
    private long H;
    private class_243 I;
    private class_1309 K;
    public static int a;
    public static boolean b;
    private final ModeSetting e = new ModeSetting("ㆇ횡￣훀㆟횡\udb80훂㆖횡\udb80툸\u31eb", new String[]{"ㆻヴￃᓦ㆜ヴￅ㑠\u31e7ヴ\udb8aゑ㆔ヴￃᓦ㆑", "ㆻ沨\udb8f泅㆜沨\udb87泋\u31e5沨\udbdf沖㆚沨\udb8f況㆑沨\udb87泋\u31e6沨\udbdf栾\u31e6沨\udbdf栵㆘沨\udbdf栰"}, new int[]{0});
    private final BooleanSetting f = new BooleanSetting("ㆼ砩\udf79砖㆐砩\udf79粸㆖砩\udf79粸㆐砩\udbd7硂㆔砩\udf79碎\u31e8砩\udf79砖㇯砩\udf79粵㖄砩\udf79砖㆔砩\udbd7硁\u31e6砩\udbd7硅㆚砩\udf79粹㆞砩\udf79粸", Bool.from(0));
    private final SettingGroup g = new SettingGroup("ㆺろￃケ\u31edろￃᒞ㆑ろ\uffc0ュ㆙ろￃサ\u31e5ろ\udb8aユ\u31e4ろￃゼ㆝ろￃᒠ㆜").a(() -> {
        return Boolean.valueOf(Bool.from(this.f.a() ? 0 : 1));
    });
    private final ModeSetting h = new ModeSetting("ㆆᅊ\uffffᄨ㆛ᅊ\ufffb㕁㇣ᅊ\uffff㕂\u31e5ᅊￇ㑭㆜ᅊￇᅾ", new String[]{"ㆅ塧\udbd7峵\u31e4塧\udbd7峴㇢塧\udbd7峵", "ㆼс㆞р㆔", "ㆅ֞\uffff\ueff0\udbffֳ㆜֞\uffff\uefff\udbff℔", "ㆅи\u31ebн㆜е", "ㆳ⠕\udf79అ㆑⠕\udf79⡵㆐⠕\udf79ళ", "ㆰ运\udb8e\uabfb㆟运\udb8e꯴㆔运\udb8c迩"}, "ㆅ鉏￩鈥\u31e4鉏￩뙬㇢鉏￩鈥").a(() -> {
        return Boolean.valueOf(Bool.from(this.f.a() ? 0 : 1));
    });
    private final ModeSetting i = new ModeSetting("ㆄ镮\ufffb锉㆒镮\ufffb镐㆘镮\uffff釠㇠镮\ufffb镐㆓镮\ufffb镐㆞镮\ufffb镐", new String[]{"ㆄ瘎\udf41瘳㆔瘎\udf41刣㆜瘎ﻻ癨\u31e6瘎\udf41瘺㇣瘎\udf41刧㆔瘎ﻻ犏", "ㆵе㆓ ㆞о㆟л㆜з㆜й", "ㆵ钛\uffc0낶㆓钛ￃ낸㇠钛\uffc0铻㆓钛\uffc0铻㆞钛\uffc0铻", "ㆻ沎\udb8f泩㆜沎\udb8f泬\u31eb沎\udbdf河㆑沎\udbdf䢞㆜沎\udbdf沴"}, "ㆄ靲\udb85霞㆔靲\udb85鏻㆜靲\udb83靂\u31e6靲\udb85霝㇣靲\udb85鏽㆔靲\udb83덕").a(() -> {
        return Boolean.valueOf(Bool.from(this.f.a() ? 0 : 1));
    });
    private final SliderSetting j = new SliderSetting("ㆾо㆟и㇣е\u31e5т㆖о", 4.0f, 1.0f, 20.0f, 1.0f).a(() -> {
        return Boolean.valueOf(Bool.from(this.f.a() ? 0 : 1));
    });
    private final SliderSetting k = new SliderSetting("ㆄ춥\udf6f줰㆓춥\udf6f촉㆑춥\udf6e\ue8bb", 0.3f, 0.1f, 0.75f, 0.05f).a(() -> {
        return Boolean.valueOf(Bool.from(this.f.a() ? 0 : 1));
    });
    private final SliderSetting l = new SliderSetting("ㆶᛙ\udb80ᛩ㆑ᛙ￣㋵\u31ebᛙ￠㉄㆒ᛙ￣ᚺ㆓ᛙ￣㋊㆜", 20.0f, 10.0f, 50.0f, 5.0f).a(() -> {
        return Boolean.valueOf(Bool.from(this.f.a() ? 0 : 1));
    });
    private final SliderSetting m = new SliderSetting("ㆅ칪ﻏ쫸㆟칪ﻏ쫰㖄칪\udb88\uea45㆔칪ﻏ치㆟칪\udb88\uea77\u31e6칪ﻏ쫰", 0.3f, 0.15f, 0.35f, 0.01f).a(() -> {
        int i;
        if (this.f.a()) {
            if (b) {
            }
            i = 0;
        } else {
            i = 1;
        }
        return Boolean.valueOf(Bool.from(i));
    });
    private final BooleanSetting n = new BooleanSetting("ㆂ⻝\udf62⺳㆑⻝\udb8d⩂㖄⻝\udf62્㆟⻝\udf62ૻ㆑⻝\udf62\u0af6\u31e6⻝\udf62⺰", Bool.from(45027861)).a(() -> {
        return Boolean.valueOf(Bool.from(this.f.a() ? 0 : 1));
    });
    private final ColorSetting o = new ColorSetting("ㆾ檢\udbdd渰\u31e5檢\udf72亇㆚檢\udbdd檕㆙檢\udf72櫋㆝檢\udb8d樅㇢檢\udbdd渲㆑檢\udf72亇", Color.WHITE).a(() -> {
        return Boolean.valueOf(Bool.from((this.n.a() || this.f.a()) ? 0 : 1));
    });
    private final SettingGroup p = new SettingGroup("ㆇ謭\udf75講㆔謭\udf74꼷").a(() -> {
        return (this.f.a() && this.e.b("蚈ꡮꈟꡞ舓곀蚈ꡮ蚴ꡞ舂豺蚈ꡨꊮꡞ蚽꠶蚈ꡮ舔ꡞ舓곀蚈ꡮ蛭")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ModeSetting q = new ModeSetting("ㆆ홓ﻻ\uf27d㆛홓￩홥㇣홓ﻻ혵\u31e5홓\udf41틂㆜홓\udf41홯", new String[]{"ㆅе\u31e4д㇢е", "ㆼ낢\udb8a됁㆞낢\udb8a閻㆔", "ㆅ㩲\udf70㨙㆑㩲\udf70㻶㆜㩲\udf70㨙㆞㩲\udf70㻰", "ㆅƌ\udb87\ueba8\udbcfԽ㆜ƌ\udbde", "ㆳ뵕\udf6c봴㆑뵕\udf6c題㆐뵕\udf6c봵", "ㆰ塅\udbd7塻㆟塅\udbd7籉㆔塅\udf79峀"}, "ㆅ䷃\udf6e槭\u31e4䷃\udf6e䶤㇢䷃\udf6e槭").a(() -> {
        return (this.f.a() && this.e.b("媽㈴帻㉟縧㛀媽㈴纟㉟義㉦媽㉩帧㉟纻㛴媽㈴嫔㉟縧㛀媽㈴嫒")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ModeSetting r = new ModeSetting("ㆄ㲡\udbdf㠵㆒㲡\udbdf㲖㆘㲡\udb87㲔㇠㲡\udbdf㲖㆓㲡\udbdf㲖㆞㲡\udbdf㲖", new String[]{"ㆄ礿\udf7d礍㆔礿\udf7d神㆜礿\udb49崸\u31e6礿\udf7d綸㇣礿\udf7d綽㆔礿\udb49崩", "ㆵ盹￣牵㆓盹￠牠㆞盹￣牾㆟盹￣牻㆜盹￣变㆜盹￣特", "ㆵ변\udb8f볰㆓변\udbd1飁㇠변\udb8f벨㆓변\udb8f벨㆞변\udb8f벨", "ㆻр㆜т\u31ebж㆑н㆜е"}, "ㆄ絉\udf6c奇㆔絉\udf6c奘㆜絉\udb48紩\u31e6絉\udf6c奞㇣絉\udf6c紭㆔絉\udb48秏").a(() -> {
        return (this.f.a() && this.e.b("媼\uf03d帻р媼\uf03d纙 媼\uf060帧д媼\uf03d嫑р媼\uf03d纰")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting s = new SliderSetting("ㆾ핆\ufffb\uf15d㆟핆\ufffb픨㇣핆\ufffb핰\u31e5핆ￄ\uf06d㆖핆\ufffb\uf15d", 4.0f, 1.0f, 20.0f, 1.0f).a(() -> {
        return (this.f.a() && this.e.b("媿➺媏⟐嫒➼媿➺纫⟐媆ϸ媿⟧帧⟐嫖ϱ媿➺嫕⟐嫒➼媿➺帑")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting t = new SliderSetting("ㆄ礫\udf7d綰㆓礫\udf7d綼㆑礫\udb49祆", 0.3f, 0.1f, 0.75f, 0.05f).a(() -> {
        return (this.f.a() && this.e.b("媾ᥐ嫞᤹娘㶤媾ᥐ纕᤹娙ᤉ媾ᤍ媏д媾ᥐ嫒᤹娘㶤媾ᥐ羪")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting u = new SliderSetting("ㆶ䤇\udb49䥥㆑䤇\udf7d䤼\u31eb䤇\udb48洯㆒䤇\udf7d洊㆓䤇\udf7d䤸㆜", 20.0f, 10.0f, 50.0f, 5.0f).a(() -> {
        return (this.f.a() && this.e.b("媹⪰娞⫚媋⫩媹⪰纓⫚帴ไ媹⫭媎⫚帤⪲媹⪰纵⫚媋⫩媹⪰嫔")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting v = new SliderSetting("ㆅ꤇\udf7d贛㆟꤇\udf7dꤱ㖄р㆔꤇\udf7dꤴ㆟꤇\udb49궑\u31e6꤇\udf7dꤱ", 0.3f, 0.15f, 0.35f, 0.01f).a(() -> {
        return (this.f.a() && this.e.b("媸튮帻틋媇홀媸튮纗틋纴\uf6e5媸틳帧틋纷\uf6ec媸튮嫗틋媇홀媸튮嫑")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final BooleanSetting w = new BooleanSetting("ㆂ갉\udf69갰㆑갉\udf68ꢂ㖄갉\udf69蠃㆟갉\udf69蠊㆑갉\udf69갸\u31e6갉\udf69걠", true).a(() -> {
        if (this.f.a()) {
            if (this.e.b("媻J帻р媻J纕2媋$媈\u0016庫$嫕┰廟$嫕H")) {
                return Boolean.valueOf(Bool.from(1));
            }
        } else if (b) {
            throw new IllegalStateException();
        }
        return Boolean.valueOf(Bool.from(0));
    });
    private final ColorSetting x = new ColorSetting("ㆾ㦲\udf7f㴰\u31e5㦲\udf7e㧒㆚㦲\udf7f㦄㆙㦲\udf7e㦈㆝㦲\udf6f㦏㇢㦲\udf7f㧗㆑㦲\udf7e㧒", Color.WHITE).a(() -> {
        return (this.f.a() && this.e.b("媺\ue78a帻р媺\ue78a嫞 媺\ue7d7帧д媺\ue78a帔р媺\ue78a嫐") && !this.w.a()) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SettingGroup y = new SettingGroup("ㆆᓆￅデ\u31e6ᓆￅロ㆘").a(() -> {
        return (this.f.a() && this.e.b("媵섵嫒셑纝엀媵섵嫜셑纡셡媵셨帥셑纥섿媵섵羡셑纝엁媵섵纚셑纡셡媵셨娓셑纥\ue571媵셨娓셑纥엵媵섵纹셑纥성")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ModeSetting z = new ModeSetting("ㆆ돇\udbd6韢㆛돇\udb86뎦㇣돇\udbd6돶\u31e5돇\udbd2뎩㆜돇\udbd2뎨", new String[]{"ㆅ퇳\ufff8핵\u31e4퇳\ufff8톚㇢퇳\ufff8핵", "ㆼ黆\udb8d麪㆞黆\udb8d麨㆔", "ㆅꊁ\udbd0蚛㆑ꊁ\udbd0ꊷ㆜ꊁ\udbd0蚛㆞ꊁ\udbd0蚂", "ㆅ槒\udf7e榾\u31eb槒\udf7e䳆㆜槒\udf7e䷼", "ㆳв㆑з㆐а", "ㆰ䄔ￇ䅻㆟䄔ￇ攚㆔䄔\uffff䖀"}, "ㆅ薛ￊꆰ\u31e4薛ￊꆷ㇢薛ￊꆰ").a(() -> {
        return (this.f.a() && this.e.b("媴⮬羔⯆帬⭥媴⮬嫙⯆嫕\u0fe9媴⯱帥⯆媅࿄媴⮬帚⯆帬⽁媴⮬纞⯆嫕\u0fe9媴⯱带⯆媅⯽媴⯱带⯆媅⯷媴⮬嫛⯆媅\u0fea")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ModeSetting A = new ModeSetting("ㆄ녲\uffff넑㆒녲\uffff뗸㆘녲\ufffb뗠㇠녲\uffff뗸㆓녲\uffff뗸㆞녲\uffff뗸", new String[]{"ㆄ⚽\udb80⛛㆔⚽\udb80☞㆜⚽￣⚄\u31e6⚽\udb80∸㇣⚽\udb80⚉㆔⚽￣⚍", "ㆵе㆓ ㆞о㆟л㆜з㆜й", "ㆵ彝\udbdc弴㆓彝\udf74範㇠彝\udbdc强㆓彝\udbdc强㆞彝\udbdc强", "ㆻᫍ\udbdd᪤㆜ᫍ\udbdd᪩\u31ebᫍ\udf72\u1af5㆑ᫍ\udf72\u1aff㆜ᫍ\udf72㻌"}, "ㆄꉄ￩虇㆔ꉄ￩虘㆜ꉄｵꈩ\u31e6ꉄ￩虞㇣ꉄ￩ꈭ㆔ꉄｵꛏ").a(() -> {
        return (this.f.a() && this.e.b("媢젩媓졍帴쳀媢젩縸졍帥\uec69媢존帥졍媚졻媢젩媟졍帴쳁媢젩纲졍帥\uec69媢존媒졍媚졾媢존媒졍媚\uec6f媢젩媞졍媚졲")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting B = new SliderSetting("ㆾ낆ￃ냮㆟낆ￃ钛㇣낆ￃ鐑\u31e5낆\udb8a냪㆖낆ￃ냮", 4.0f, 1.0f, 20.0f, 1.0f).a(() -> {
        if (this.f.a()) {
            if (this.e.b("嫝礧媹礕婻祼嫝礧幜礕婺崸嫝祺嫠礕幏祽嫝礧幚礕婻礪嫝礧媿礕婺崸嫝祺嫧礕幏祸嫝祺嫧礕幏崶嫝礧媽礕幏崻")) {
                return Boolean.valueOf(Bool.from(1));
            }
            if (b) {
                throw new RuntimeException();
            }
        }
        return Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting C = new SliderSetting("ㆄᲴ\udbdfᠰ㆓Ჴ\udbdf㦓㆑Ჴ\udb8f㢣", 0.3f, 0.1f, 0.75f, 0.05f).a(() -> {
        return (this.f.a() && this.e.b("嫜䣿绲䣎媴䢮嫜䣿幜䣎媼䢣嫜䢢嫥䣎嫢泛嫜䣿幚䣎媴䱁嫜䣿幑䣎媼䢣嫜䢢嫠䣎嫢泤嫜䢢嫠䣎嫢䣵嫜䣿嫬䣎嫢䣳")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting D = new SliderSetting("ㆶ욚￣숀㆑욚\udb80웿\u31eb욚\udbd0\ue286㆒욚\udb80웽㆓욚\udb80\ue29c㆜", 20.0f, 10.0f, 50.0f, 5.0f).a(() -> {
        return (this.f.a() && this.e.b("嫟᪙绰р嫟᪙幜᪭媽᫄嫟᫄嫣᪭嫭᪒嫟᪙媿с嫟᪙媸᪭媽᫄嫟᫄嫦᪭嫭᫂嫟᫄嫦᪭嫭ḵ嫟᪙幘᪭嫭Ḱ")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting E = new SliderSetting("ㆅ㊨\udbd0㊓㆟㊨\udbd0㘰㖄㊨￠ᚡ㆔㊨\udbd0㘷㆟㊨￠㊒\u31e6㊨\udbd0㘰", 0.3f, 0.15f, 0.35f, 0.01f).a(() -> {
        return (this.f.a() && this.e.b("嫞ꁁ维ꁾ嫪葚嫞ꁁ婹ꁾ绰ꓠ嫞ꀜ嫤ꁾ嫫蕒嫞ꁁ嫮ꁾ嫪葢嫞ꁁ翾ꁾ绰ꓠ嫞ꀜ嫣ꁾ嫫ꀐ嫞ꀜ嫣ꁾ嫫ꓵ嫞ꁁ幘ꁾ嫫ꃕ")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final BooleanSetting F = new BooleanSetting("ㆂ⎐\udbd2⏰㆑⎐\udbd6✂㖄⎐\udbd2✺㆟⎐\udbd2⏻㆑⎐\udbd2⏽\u31e6⎐\udbd2\u07bb", Bool.from(1175694691)).a(() -> {
        return (this.f.a() && this.e.b("嫙롱绲롏幏룥嫙롱媹롏幞鱩嫙렬嫦롏嫡鱄嫙롱幚롏幏볁嫙롱媺롏幞鱩嫙렬统롏嫡롽嫙렬统롏嫡롷嫙롱幘롏嫡鱪")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ColorSetting G = new ColorSetting("ㆾ№ￇԹ\u31e5№\uffff▂㆚№ￇ▼㆙№\uffff℣㆝№ￄԺ㇢№ￇԷ㆑№\uffff▂", Color.WHITE).a(() -> {
        return (this.f.a() && this.e.b("嫘礝绌礯婾綀嫘礝嫨礯婿祉嫘祀绗礯幊禈嫘礝婿礯婾尺嫘礝媹礯婿祉嫘祀繂礯幊綾嫘祀繂礯幊綵嫘礝幘礯幊礙") && !this.F.a()) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private boolean J = Bool.from(0);

    @EventHandler
    public void a(AttackEntityEvent attackEntityEvent) {
        int iB;
        if (this.e.b("Პ킹㢸퐠㢴푁Პ킹\u181c퐠Ხ퐘Პ풍㢕퐠\u1cfe킴Პ킹\u1cfd퐠㢴푁Პ킹Ჩ") && attackEntityEvent.a() != c.field_1724 && (attackEntityEvent.a() instanceof class_1309)) {
            class_1309 class_1309VarA = attackEntityEvent.a();
            class_243 class_243Var = new class_243(class_1309VarA.method_23317(), class_1309VarA.method_23318() + ((double) (class_1309VarA.method_18381(class_1309VarA.method_18376()) / 2.0f)), class_1309VarA.method_23321());
            if (this.f.a()) {
                iB = this.s.b() * 3;
            } else {
                iB = this.j.b() * 3;
            }
            int i = iB;
            for (int i2 = 0; i2 < i; i2++) {
                a(class_243Var, 0.02d, f("㗅뛯Ქ뉴㗐뛯Ქ뉡㗇뛯Ქ뚃").getRGB(), "㗅t㗐a㗇k");
            }
        }
    }

    @EventHandler
    public void a(TotemPopEvent totemPopEvent) {
        if (this.e.b("葟驏萻빕萵뫀葟驏萵빕胍빥葟驎葧빕ꅲ驲葟驏萱빕萵빩葟驏胑빕胍빥葟驎ꁾ빕ꅲ븼葟驎ꁾ빕ꅲ驔葟驏萼빕ꅲ븵")) {
            this.K = totemPopEvent.a();
            this.I = new class_243(this.K.method_23317(), this.K.method_23318() + ((double) this.K.method_18381(this.K.method_18376())), this.K.method_23321());
            this.H = System.currentTimeMillis();
            this.J = Bool.from(1);
        }
    }

    @EventHandler
    public void a(WorldRenderStartEvent worldRenderStartEvent) {
        class_243 class_243Var;
        if (this.e.b("Ꝝ㪲ꜾẺꏞ㪲Ꝝ㪲艳ẺꝡᨠꝜẂꝧẺꜱᨽꝜ㪲ꜲẺꏞẂꝜ㪲ꟴẺꝡᨠꝜẂꜶẺꜱᨾꝜẂꜶẺꜱỞꝜ㪲ꝠẺꜱᨰ") && this.J) {
            if (System.currentTimeMillis() - this.H > 1500) {
                this.J = Bool.from(0);
                this.K = null;
                return;
            }
            if (this.K != null && this.K.method_5805()) {
                this.I = new class_243(this.K.method_23317(), this.K.method_23318() + (((double) this.K.method_17682()) / 2.0d), this.K.method_23321());
            }
            for (int i = 0; i < 2; i++) {
                do {
                    class_243Var = new class_243(ThreadLocalRandom.current().nextDouble(-1.0d, 1.0d), ThreadLocalRandom.current().nextDouble(0.1d, 1.0d), ThreadLocalRandom.current().nextDouble(-1.0d, 1.0d));
                } while (class_243Var.method_1027() > 1.0d);
                HudServiceRegistry.PARTICLES.a(this.I, class_243Var.method_1029().method_1021(0.4d), !this.f.a() ? this.l.b() : this.D.b(), !this.f.a() ? this.k.a() : this.C.a(), g("ꝜⳳꏐⲘꝭࢌꝜⳳꏐⲘꝭⲥꝜⳳꏉ"), !ThreadLocalRandom.current().nextBoolean() ? 327424 : 16776983, !this.f.a() ? this.i.d() : this.A.d());
            }
        }
    }

    private void a(class_243 class_243Var, double d, int i, String str) {
        int iA = ColorUtils.a(i);
        int iB = !this.f.a() ? this.j.b() : a(str);
        int iB2 = !this.f.a() ? this.l.b() : c(str);
        int i2 = (iB2 & (-11)) - ((iB2 ^ (-1)) & 10);
        int i3 = (iB2 | 10) + (iB2 & 10);
        float fA = !this.f.a() ? this.k.a() : b(str);
        float f = fA - 0.05f;
        float f2 = fA + 0.05f;
        double dA = !this.f.a() ? this.m.a() : d(str);
        String strD = !this.f.a() ? this.i.d() : e(str);
        for (int i4 = 0; i4 < iB; i4++) {
            int iNextInt = ThreadLocalRandom.current().nextInt(i2, i3);
            float fNextFloat = f + (ThreadLocalRandom.current().nextFloat() * (f2 - f));
            class_243 class_243Var2 = new class_243(ThreadLocalRandom.current().nextDouble(-d, d), ThreadLocalRandom.current().nextDouble(0.0d, d), ThreadLocalRandom.current().nextDouble(-d, d));
            if (class_243Var2.method_1027() > 0.0d) {
                class_243Var2 = class_243Var2.method_1029().method_1021(ThreadLocalRandom.current().nextDouble(0.005d, dA));
            }
            HudServiceRegistry.PARTICLES.a(class_243Var, class_243Var2, iNextInt, fNextFloat, g(str), iA, strD);
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int a(String str) {
        switch (str) {
            case "⟈➡⌴⟈➡➕⟈➡⟂":
                return this.s.b();
            case "촩쵎촮촩쵎촩":
                return this.B.b();
            default:
                return this.j.b();
        }
    }

    private float b(String str) {
        switch (str) {
            case "ᚩᛀtᚩ㊢aᚩᛁk":
                return this.t.a();
            case "ᚩ軨㊢躌ሰꪎᚩ軨㊢躌ሰꪬᚩ軨㊂":
                return this.C.a();
            default:
                return this.k.a();
        }
    }

    private int c(String str) {
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1407259064:
                if (str.equals("幨\ua7ea穤ꞅ幑莆幨\ua7ea幕ꞅ幑\ua7e4幨\ua7ea筼ꞅ幑莢")) {
                    b2 = 0;
                }
                break;
            case 110549953:
                if (str.equals("幨禛幕秹嫨秀幨禛幕秹嫨絥幨禛穊")) {
                    b2 = 1;
                }
                break;
        }
        switch (b2) {
            case EventPriority.MEDIUM /* 0 */:
                return this.u.b();
            case ConfigState.a /* 1 */:
                return this.D.b();
            default:
                return this.l.b();
        }
    }

    private double d(String str) {
        switch (str) {
            case "ॺ塘ृ堳෸堀ॺ塘Ⱬ堳෸岡ॺ塘ू堳෸岫":
                return this.v.a();
            case "ॺ摽Ⱬ搕ॊ搩ॺ摽Ⱬ搕ॊ䀃ॺ摽ो":
                return this.E.a();
            default:
                return this.m.a();
        }
    }

    private String e(String str) {
        switch (str) {
            case "ⴢ賤ऀ貊ⴛꢒⴢ賤ⵀ貊ⴛꢮⴢ賤ऎ貊ⴛꦐ":
                return this.r.d();
            case "ⴢ版ⵀ爩࠱皯ⴢ版ⵀ爩࠱皥ⴢ版ⵊ":
                return this.A.d();
            default:
                return this.i.d();
        }
    }

    private Color f(String str) {
        Color colorN;
        if (this.f.a()) {
            switch (str) {
                case "వ꤃ౕ궎ࢡ궶వ꤃⠕궎ࢡ視వ꤃అ궎ࢡ귫":
                    return !this.w.a() ? this.x.a() : ModuleRegistry.CLIENT_COLOR.n();
                case "వꛉ⠕ꉄ࢞虦వꛉ⠕ꉄ࢞虄వꛉఉ":
                    if (this.F.a()) {
                        colorN = ModuleRegistry.CLIENT_COLOR.n();
                    } else {
                        colorN = this.G.a();
                    }
                    return colorN;
            }
        }
        return !this.n.a() ? this.o.a() : ModuleRegistry.CLIENT_COLOR.n();
    }

    private class_2960 g(String str) {
        String strD;
        if (this.f.a()) {
            switch (str) {
                case "哢㫰烌Ờ哐㯏哢㫰烊a哢㫰烈Ờ哐㫍":
                    strD = this.q.d();
                    break;
                case "哢牥烊噍灸牬哢牥烊噍灸嘤哢牥咈":
                    strD = this.z.d();
                    break;
                default:
                    strD = this.h.d();
                    break;
            }
        } else {
            strD = this.h.d();
        }
        switch (strD) {
            case "哢衉烌걕健갶哢衱偤걕健衕哢衱偢걕健갶":
                return class_2960.method_60655("哢얶哖u哢얶咎s哢얶烶", "哢婛烊繱哕繎哢婛灸繱哕繀哢婛烲繱哕绗哢婛烶繱哕竳哢婤咋繱哕竰哢婛烌繱哕绗哢婛烊繱哕繁哢婛烈繱哕繂哢婛烶繱偽端哢婛偌繱哕繎哢婛烌繱哕绗哢婛烊繱偽繇哢婛哖繱哕繇哢婛烀");
            case "哢玓哕垀咋圤哢玓哝垀咋匀哢玓哖":
                return class_2960.method_60655("哢Þ哖⓱烎⁵哢Þ咎⓱烎\u2073哢Þ烶", "哢꜉烊茬咈螥哢꜉灸茬咈螴哢꜉烲茬咈螲哢꜉烶茬咈螳哢Ꜷ咋茬咈螰哢꜉烌茬咈螲哢꜉烊茬咈茑哢꜉烈茬咈荅哢꜉烶茬咎螯哢꜉咇茬咈螰哢꜉烌茬咈螲哢꜉烮茬咈荅哢꜉烶茬咎荀哢꜉哖茬咈荀哢꜉烀");
            case "哢華烌н哢華烲ж哢華灸н哢華哝а":
                return class_2960.method_60655("哢꠶哖谓哚豰哢꠶咎谓哚袳哢꠶烶", "哢㡓烊᱿側ᣥ哢㡓灸᱿側ᰚ哢㡓烲᱿側ᰖ哢㡓烶᱿側\u1c4b哢㡬咋᱿側ᰛ哢㡓烌᱿側ᰖ哢㡓烊᱿側ᣩ哢㡓烈᱿側ᰐ哢㡓烶᱿哚᱀哢㡓咇᱿側ᣮ哢㡓咋᱿側㥘哢㡓烇᱿側ᰐ哢㡓烌᱿側᳞哢㡓烶᱿哚ᣮ哢㡓哖᱿側ᣮ哢㡓烀");
            case "哢논烌镣烶锄哢년咃镣烶釽哢논灸镣烶镝":
                return class_2960.method_60655("哢\uded3哖\ufaf1咀\ufe75哢\uded3咎\ufaf1咀頋哢\uded3烶", "哢\ufaf9烊e哢\ufaf9灸t哢\ufaf9烲r哢\ufaf9烶s哢陼咋p哢\ufaf9烌r哢\ufaf9烊i哢\ufaf9烈l哢\ufaf9烶/哢\ufaf9烀l哢\ufaf9咋w哢陼咏p哢\ufaf9咏g");
            case "哢韙偳도哛돳哢韙烲도哛靓哢韙烊도哛돰":
                return class_2960.method_60655("哢걖哖衳偤蠞哢걖咎衳偤蠚哢걖烶", "哢揗烊䟾哟䟍哢揗灸䟾哟䞟哢揗烲䟾哟䞛哢揗烶䟾哟拜哢揨咋䟾哟䞞哢揗烌䟾哟䞛哢揗烊䟾哟䟂哢揗烈䟾哟䍬哢揗烶䟾哛䝚哢揗咇䟾哟䞟哢揗烌䟾哟䞛哢揨咏䟾哟䞞哢揗咏䟾哟䍧");
            case "哢藍偰ꇑ烵藉哢藍热ꇑ烵ꆹ哢藍哖ꇑ烴ꕀ":
                return class_2960.method_60655("哢ꆏ哖薪烵脵哢ꆏ咎薪烵薜哢ꆏ烶", "哢\uead6烊컷哐쩥哢\uead6灸컷哐캜哢\uead6烲컷哐\uebdd哢\uead6烶컷哐캚哢\ueae9咋컷哐쩰哢\uead6烌컷哐\uebdd哢\uead6烊컷哐캕哢\uead6烈컷哐쩬哢\uead6烶컷偿쩯哢\uead6烉컷哐쩯哢\uead6咎컷哐쩬哢\uead6烌컷哐\uebdd哢\ueae9咏컷哐쩰哢\uead6咏컷哐쩧");
            default:
                return class_2960.method_60655("哢ꇑ哖藴烴ꃚ哢ꇑ咎藴烴薛哢ꇑ烶", "哢龈烊뮮咃뼥哢龈灸뮮咃뮛哢龈烲뮮咃뼲哢龈烶뮮咃뼳哢龷咋뮮咃묅哢龈烌뮮咃뼲哢龈烊뮮咃믍哢龈烈뮮咃麃哢龈烶뮮咁믁哢龈偌뮮咃뼥哢龈烌뮮咃뼲哢龈烊뮮咁뼮哢龈哖뮮咃뼮哢龈烀");
        }
    }

    @Override
    public void f() {
        super.f();
        this.J = Bool.from(0);
        this.K = null;
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
