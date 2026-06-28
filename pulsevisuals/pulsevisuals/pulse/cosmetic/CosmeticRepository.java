package pulse.cosmetic;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import ru.pulse.Pulse;

public class CosmeticRepository {
    private static CosmeticRepository c;
    private final Map<Integer, CosmeticModel> d = new ConcurrentHashMap();
    private final Map<String, class_2960> e = new ConcurrentHashMap();
    public static int a;
    public static boolean b;

    public static CosmeticRepository a() {
        if (c == null) {
            c = new CosmeticRepository();
        }
        return c;
    }

    public CosmeticModel a(String str) {
        return a(str, (class_2960) null, -1);
    }

    public CosmeticModel a(String str, class_2960 class_2960Var) {
        return a(str, class_2960Var, -1);
    }

    public CosmeticModel a(String str, class_2960 class_2960Var, int i) {
        try {
            return a(new JsonParser().parse(str).getAsJsonObject(), class_2960Var, i);
        } catch (Exception e) {
            Pulse.getLOGGER().error(a("лҐќе™…лҐЄе™\u0098лҐЄе\u0098—лҐґе™\u0098лҐ№е™“лҐ±е™™лҐїе\u0098—лҐ»е™\u0098лҐ«е™љлҐЅе™ѓлҐ±е™”л¤ёе™‘лҐЄе™\u0098лҐµе\u0098—лҐ’е™¤лҐ—е™№л¤ёе™„лҐ¬е™…лҐ±е™™лҐї", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘ґ}кџµк’ёкЃґк¤‘зµїи№‰\u2435и¬»г‘ёs\ua7e2к’°кЃЈкҐЉзµ•и№…в‘©и¬єг‘Іf\ua7efк’¶кЃќк¤Љзµ·и№Ћв‘їи¬Ґ", 1099354016, 1139828455, 241657159, 1646735), e);
            return null;
        }
    }

    public CosmeticModel a(JsonObject jsonObject) {
        return a(jsonObject, (class_2960) null, -1);
    }

    public CosmeticModel a(JsonObject jsonObject, class_2960 class_2960Var, int i) {
        int asInt;
        int asInt2;
        try {
            if (jsonObject.has(a("лҐ¶к“ лҐµк“¤", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘ґ}кџµк’ёкЃґк¤‘зµїи№‰\u2435и¬»г‘ёs\ua7e2к’°кЃЈкҐЉзµ•и№…в‘©и¬єг‘Іf\ua7efк’¶кЃќк¤Љзµ·и№Ћв‘їи¬Ґ", 1099354016, 1142757521, 48378647, 4575801))) {

                if (jsonObject.has("┪ದ↤ఆ┟⤔┪ದ╉ఆ┟⠪┪ದ▀")) {

                    String asString = jsonObject.get("┪샐↧쁼╃쁎┪샐↤쁼╃샐").getAsString();
                    if (i <= 0) {

                        if (jsonObject.has("┪䮥↠䬁└漭")) {

                            asInt = jsonObject.get("┪迖↠轾↽輘").getAsInt();
                        } else {
                            asInt = asString.hashCode();
                        }
                    } else {
                        asInt = i;
                    }
                    int i6 = asInt;

                    if (jsonObject.has("┪钖↪鐿┒邡┪钖↽鐿┒鐎┪钖╆鐿┒邯┪钖┕鐿┒鑑")) {

                        asInt2 = jsonObject.get("┪\ue313↪a┪\ue313↽e┪\ue313╆o┪\ue313┕y").getAsInt();
                    } else {
                        asInt2 = 1;
                    }
                    CosmeticModel cosmeticModel = new CosmeticModel(asString, i6, asInt2);

                    cosmeticModel.a(jsonObject.getAsJsonObject("┪\ue26d↤o┪\ue26d╉e┪\ue26d▀").toString());
                    if (class_2960Var != null) {
                        cosmeticModel.a(class_2960Var);
                    } else {

                        if (jsonObject.has("┪썸↽쏔╊쏤┪썸↱쏔╊쎲┪썸↼쏔╊쎱┪썸└")) {

                            cosmeticModel.a(a(asString, i6, jsonObject.get("┪\udd21↽e┪\udd21↱t┪\udd21↼r┪\udd21└").getAsString()));
                        }
                    }
                    a(jsonObject, cosmeticModel);

                    if (jsonObject.has("┪\ue3f6↡e┪\ue3f6↠g┪\ue3f6↡t")) {

                        cosmeticModel.h(jsonObject.get("┪栯↡梉╇棦┪栯↠梉╇氧┪栯↡梉╇䲆").getAsFloat());
                    }

                    if (jsonObject.has("┪ꈽ↺ꊗīꊦ┪ꈽ\u0007ꊗīꊮ┪ꈽ└")) {

                        cosmeticModel.a(jsonObject.get("┪멮↺뫅╅몢┪멮\u0007뫅╅黧┪멮└").getAsFloat());
                    }

                    if (jsonObject.has("┪燜┐煻Č焙┪燜└煻Č焘┪燜↠煻Č痥┪燜┖煻Č焓┪燜↪煻Č痡┪燜▀煻Č痥")) {

                        cosmeticModel.i(jsonObject.get("┪ᾑ┐ἰ↼ὗ┪ᾑ└ἰ↼᮶┪ᾑ↠ἰ↼ᮥ┪ᾑ┖ἰ↼㬘┪ᾑ↪ἰ↼ᮡ┪ᾑ▀ἰ↼ᮥ").getAsFloat());
                    }

                    if (jsonObject.has("┪\ueca1┐r┪\ueca1└v┪\ueca1↠e┪\ueca1┖Y")) {

                        cosmeticModel.j(jsonObject.get("┪ᖄ┐ᔥķᆲ┪ᖄ└ᔥķᕊ┪ᖄ↠ᔥķᆥ┪ᖄ┖ᔥķᔘ").getAsFloat());
                    }

                    if (jsonObject.has("┪秒\u0007祵▀緮┪秒↠祵▀祅┪秒\u0007祵▀練┪秒↠祵▀緯┪秒↧")) {

                        cosmeticModel.a(jsonObject.getAsJsonObject("┪헔\u0007핹ď핀┪헔↠핹ď퇭┪헔\u0007핹ď퇴┪헔↠핹ď퇯┪헔↧"));
                    }
                    this.d.put(Integer.valueOf(i6), cosmeticModel);

Pulse.getLOGGER().info("┪⣓Č⡱↡⳯┪⣓\u0007⡱↡ⳤ┪⣓└⡱↡ⳤ┪⳧╀⡱↡ⳣ┪⣓↦⡱↡ⳳ┪⣓↤⡱↡⳥┪⣓↽⡱↡⡇┪⣓↪⡱↠ൕ┪⳧╀" + asString + "┪\ufb12╀ﾉ↿￭┪Ｆ↠d┪\ufb12▁" + i6 + "┪蚋↠舗↉艼┪蚋╀舗3ꘕ┪芿└舗3\ua63b┪芿↽舗3艶┪芿┕舗3舦┪蚋▁" + String.valueOf(cosmeticModel.e()));
                    return cosmeticModel;
                }
            }

            Pulse.getLOGGER().error("┪剉ĉ勬╈噮┪剉↿勬╈劈┪剉▀勬╈噩┪剉╉勬ī矏┪剉↪勬╈噯┪剉↺勬╈剈┪剉└勬╈噴┪剉↠勬╈劍┪噽╀勬╈盅┪剉Ĩ勬╈益┪剉Ă勬ī勑┪噽╀勬╈剈┪剉↠勬╈勝┪剉↺勬╈噩┪剉↧勬╈劌┪噽╀勬╈噮┪剉\u0007勬╈剈┪剉└勬ī矏┪剉↦勬╈噲┪噽╀勬╈剈┪剉↦勬╈勜┪剉└勬╈噬");
            return null;
        } catch (Exception e) {
            Pulse.getLOGGER().error("┪ด╍r┪ด┕ິ↺ਯ┪ด┕ິ┕ਠ┪ด▀ິ↺ਯ┪ด\u0007ິ↺ਤ┪ด↠ິ↺\u0e80┪ด╆ິ┕ਠ┪ด↪ິ↺ਯ┪ด↺ິ↺ਭ┪ด└ິ↺\u0a34┪ด↠ິ↺ਣ", e);
            return null;
        }
    }

    private void a(JsonObject jsonObject, CosmeticModel cosmeticModel) {
        if (jsonObject.has("峪て峑ᑍ峔だ峪て塺")) {
            cosmeticModel.a(AttachmentPoint.a(jsonObject.get("峪熞峑喱磷儯峪熞塺").getAsInt()));
        }
        if (jsonObject.has("峪綞塺妱塡崣峪綞岃妱塡妅峪綞岂")) {
            cosmeticModel.a(jsonObject.get("峪Ɍ塺♤硺⋣峪Ɍ岃♤硺☂峪Ɍ岂").getAsFloat());
        }
        if (jsonObject.has("峪獬塱")) {
            cosmeticModel.b(jsonObject.get("峪룋塱").getAsFloat());
        }
        if (jsonObject.has("峪眔塰")) {
            cosmeticModel.c(jsonObject.get("峪茌塰").getAsFloat());
        }
        if (jsonObject.has("峪䚦屆")) {
            cosmeticModel.d(jsonObject.get("峪鵯屆").getAsFloat());
        }
        if (jsonObject.has("峪\ueba5塰쾃峑쿤峪\ueba5峗")) {
            cosmeticModel.e(jsonObject.get("峪ᯚ塰㿳塸㿎峪ᯚ峗").getAsFloat());
        }
        if (jsonObject.has("峪ڼ峑⊔磬⊩峪ڼ塽⊔磬ڀ峪ڼ塡")) {
            cosmeticModel.f(jsonObject.get("峪ㄡ峑ᔊ磰ㄢ峪ㄡ塽ᔊ磰ᆣ峪ㄡ塡").getAsFloat());
        }
        if (jsonObject.has("峪䴯塻椃塣楬峪䴯岀椃塣䰗")) {
            cosmeticModel.g(jsonObject.get("峪邸塻뒙岅뒮峪邸岀뒙岅뒩").getAsFloat());
        }
    }

    private class_2960 a(String str, int i, String str2) {
        try {
            String str3 = str.replace("頩", "").toLowerCase() + "顖" + i;

            String str4 = "顪倒彿璋顺倒彿倮顬倒彿琻顠倒彿琹顖" + str3;
            if (this.e.containsKey(str4)) {
                return this.e.get(str4);
            }
            class_1011 class_1011VarMethod_4309 = class_1011.method_4309(new ByteArrayInputStream(Base64.getDecoder().decode(str2)));

class_2960 class_2960VarMethod_60655 = class_2960.method_60655("项ᣤ筡ᱵ顥ᣤ筡ᱳ顬", "顪䅎彺敘顺䅎彺敮顬䅎彺䅱顠䅎彺摘頦" + str3);
            Runnable runnable = () -> {
                class_310.method_1551().method_1531().method_4616(class_2960VarMethod_60655, new class_1043(class_1011VarMethod_4309));
                this.e.put(str4, class_2960VarMethod_60655);
                Pulse.getLOGGER().info("⑯\uf719\u245be⑯\uf719␀i⑯\uf719\u20fat⑯\uf719␅r⑯\uf719␅d⑯\uf3b7\u2451t⑯\uf719␅x⑯\uf719\u20fdu⑯\uf719\u2453e⑯\uf3b7\u20f3 " + String.valueOf(class_2960VarMethod_60655) + "⑯榬\u2451榔⃢榫" + class_1011VarMethod_4309.method_4307() + "⑯묄Ⓞ" + class_1011VarMethod_4309.method_4323() + "⑯뮎Ⓟ");
            };
            if (class_310.method_1551().method_18854()) {
                runnable.run();
            } else {
                class_310.method_1551().execute(runnable);
            }
            this.e.put(str4, class_2960VarMethod_60655);
            return class_2960VarMethod_60655;
        } catch (Exception e) {

            Pulse.getLOGGER().error("顏a顠l顬d頩t顦 顥o顨d頩t顬x顽u须e頩f顦r頩c顦s顤e顽i顪:頩" + str, e);
            return null;
        }
    }

    public CosmeticModel a(int i) {
        return this.d.get(Integer.valueOf(i));
    }

    public Map<Integer, CosmeticModel> b() {
        return this.d;
    }

    public void a(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    a(byteArrayOutputStream.toString(StandardCharsets.UTF_8.name()));
                    return;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e) {

            Pulse.getLOGGER().error("뎁萩돤葆뎱葴뎁萩霟葆뎱ꁦ뎁萩霟葆뎰营顥葆뎱ꁦ顨葆뎱萧뎁萩鞯葆뎱萬顮葆뎰营顪葆뎱ꁦ뎁萩鞃葆뎱ꁢ顬葆뎱葷뎁萩鞯葆뎱萢뎁萫돪葆뎱胦뎁萩霟葆뎱ꁦ顤葆뎰营뎁萩鞯葆뎱萬뎁萩뎺葆뎱ꁇ뎁萩뎸葆뎰营뎁萩鞃葆뎱葷뎁萩霟葆뎱ꁄ顨葆뎱ꁢ", e);
        }
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
