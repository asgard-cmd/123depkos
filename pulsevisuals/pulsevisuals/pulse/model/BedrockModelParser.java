package pulse.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Iterator;
import meteordevelopment.orbit.EventPriority;
import ru.pulse.Pulse;

public class BedrockModelParser {
    public static int a;
    public static boolean b;

    public static ModelDefinition a(String str) {
        try {
            return a(new JsonParser().parse(str).getAsJsonObject());
        } catch (Exception e) {

            Pulse.getLOGGER().error("ᐦ傲〳璼ᑀ璏ᐦ傲Ⴚ璼ᑀ瀬ᐦ傲ᒃ璼ᑀ璌ᐦ璂Ⴓ璼ᑀ瓜ᐦ傲ᐔ璼〉瀠ᐦ傲Ⴃ璼ᑀ璏ᐦ傲ᐕ璼ᑀ瓚ᐦ傲ᒃ璼〉瀠ᐦ傲〉璼ᑀ瀥ᐦ傲Ⴗ璼ᑀ冝ᐦ傲ᐔ璼ᑀ璊ᐦ傲Ⴘ璼〉瀠ᐦ傲Ⴞ璼ᑀ瀯ᐦ傲Ⴗ璼ᑀ瀥ᐦ傲Ⴟ", e);
            return null;
        }
    }

    private static ModelDefinition a(JsonObject jsonObject) {
        int asInt;
        JsonArray asJsonArray = jsonObject.getAsJsonArray("䋾樾莀樆䋽樾莀溥䋰樾莀橜䋲樾莀溦䋧樾ꛇ樎䋴樾莀溥䋼樾莀檘䋶樾莀橐䋡樾莀溹");
        if (asJsonArray == null || asJsonArray.size() == 0) {
            Pulse.getLOGGER().error("䋝楩ꘇ淯䊳楩ꘇ楙䋺楩ꘇ淮䋶楩ꘇ椇䋡楩ꘇ椊䋵楩ꘇ淴䊩楩ꘇ椎䋶楩ꘇ淯䋾楩ꘇ椋䋧楩ꘇ淲䋪楩ꈣ椈䋵楩ꘇ淯䋦楩ꘇ淮䋷楩ꈣ椈䋺楩ꘇ淮䊳楩ꘇ楙䋼楩ꘇ淤䋶楩ꘇ椉");
            return null;
        }
        JsonObject asJsonObject = asJsonArray.get(0).getAsJsonObject();
        JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("䋷혻芦혎䋠혻芦횖䋡혻芦혁䋣혻芦혀䋺혻芦튯䋽");
        int asInt2 = !asJsonObject2.has("䋧铺芌遥䋫铺芌遴䋦铺芌遲䋶铺芌钙䋤铺芌铇䋷铺芌遴䋻") ? 64 : asJsonObject2.get("䋧ƞꛌ\ue5c4ꝛ\ue5c9ꝝ\ue5d9ꚱԟ䋤ƞꛄ\ue5d8ꝛ\ue5d4").getAsInt();
        if (asJsonObject2.has("䋧ꞥꚙ\ua7cb䋫ꞥꚙꌴ䋦ꞥꚙꌲ䋶ꞥꚙꞝ䋻ꞥꚙ\ua7cb䋺ꞥꚙ\ua7ce䋻ꞥꚙꌴ")) {
            asInt = asJsonObject2.get("䋧ꋯꛏꙥ䋫ꋯꛏꋛ䋦ꋯꛏ꙲䋶ꋯꛏꋜ䋻ꋯꛏꙥ䋺ꋯꛏꋓ䋻ꋯꛏꋛ").getAsInt();
        } else {
            asInt = 64;
        }
        int i2 = asInt;
        ModelDefinition modelDefinition = new ModelDefinition();
        modelDefinition.b = asInt2;
        modelDefinition.c = i2;
        JsonArray asJsonArray2 = asJsonObject.getAsJsonArray("䋱퍥ꛌퟯ䋽퍥ꛌ퍝䋠");
        if (asJsonArray2 != null) {
            HashMap map = new HashMap();
            Iterator it = asJsonArray2.iterator();
            while (it.hasNext()) {
                ModelPart modelPartA = a(((JsonElement) it.next()).getAsJsonObject(), asInt2, i2);
                map.put(modelPartA.d, modelPartA);
            }
            Iterator it2 = asJsonArray2.iterator();
            while (it2.hasNext()) {
                JsonObject asJsonObject3 = ((JsonElement) it2.next()).getAsJsonObject();
                ModelPart modelPart = (ModelPart) map.get(asJsonObject3.get("䋽䥣ꘇ䷡䋾䥣ꘇ䥑").getAsString());
                if (asJsonObject3.has("䋣扶ꈎ扎䋡扶ꈎ拐䋽扶ꈎ拑")) {
                    ModelPart modelPart2 = (ModelPart) map.get(asJsonObject3.get("䋣ﯩꛃ｡䋡ﯩꛃﮀ䋽ﯩꛃﮈ").getAsString());
                    if (modelPart2 != null) {
                        modelPart2.b.add(modelPart);
                        modelPart.a = modelPart2;
                    }
                } else {
                    modelDefinition.a.add(modelPart);
                }
            }
            if (b) {
                throw new IllegalAccessError();
            }
        }
        Pulse.getLOGGER().info("䋃⾰ꚑ⾊䋡⾰ꚑ⬳䋶⾰ꚑ⬤䊳⾰ꚑ⾅䋼⾰ꚑ⬤䋶⾰ꚑ⬬䊳⾰ꚑ⬷䋺⾰ꚑ⬴䋻⾰ꈸ\u2fdc䋨⾰ꚑ⿕䊳⾰ꚑ⬴䋼⾰ꚑ⾄䊾⾰ꚑ⬬䋶⾰ꚑ⼓䋶⾰ꚑ⬬䊳⾰ꚑ⬢䋼⾰ꚑ⬮䋶⾰ꚑ⬳", Integer.valueOf(modelDefinition.a.size()));
        return modelDefinition;
    }

    private static ModelPart a(JsonObject jsonObject, int i, int i2) {
        ModelPart modelPart = new ModelPart(jsonObject.get("㚀駆㚾駼㈁鵡㚀駆ኇ駼㈁鵥").getAsString());
        if (jsonObject.has("㚀䱷ኪ䱀㈗䰨㚀䱷ኮ䱀㈗桎㚀䱷㛥")) {
            JsonArray asJsonArray = jsonObject.getAsJsonArray("㚀獞ኪ獪㛭珌㚀獞ኮ獪㛭獛㚀獞㛥");
            modelPart.f = -asJsonArray.get(0).getAsFloat();
            modelPart.g = asJsonArray.get(1).getAsFloat();
            modelPart.h = asJsonArray.get(2).getAsFloat();
        }
        if (jsonObject.has("㚀腸ኤ腃ኪꕦ㚀腸㛥腃ኪ脢㚀腸㛥腃ኪꕢ㚀腸\u128e腃ኪꕙ")) {
            JsonArray asJsonArray2 = jsonObject.getAsJsonArray("㚀᷷ኤ᷅㈑㧎㚀᷷㛥᷅㈑㧖㚀᷷㛥᷅㈑ᶨ㚀᷷\u128e᷅㈑ᶭ");
            modelPart.a((float) Math.toRadians(-asJsonArray2.get(0).getAsFloat()));
            modelPart.b((float) Math.toRadians(-asJsonArray2.get(1).getAsFloat()));
            modelPart.c((float) Math.toRadians(asJsonArray2.get(2).getAsFloat()));
        }
        if (jsonObject.has("㚀돖ኖ돮㛬띵㚀돖ኗ돮㛬띥㚀돖ኣ")) {
            Iterator it = jsonObject.getAsJsonArray("㚀꺅ኖ꺼㈜껐㚀꺅ኗ꺼㈜꺎㚀꺅ኣ").iterator();
            while (it.hasNext()) {
                modelPart.c.add(b(((JsonElement) it.next()).getAsJsonObject(), i, i2));
            }
        }
        return modelPart;
    }

    private static ModelCube b(JsonObject jsonObject, int i, int i2) {
        float[] fArr = new float[3];
        fArr[0] = 0.0f;
        fArr[1 | 0] = 0.0f;
        fArr[2] = 0.0f;
        float[] fArrA = a(jsonObject, "켐첉\ueb35젒쮙존켐첉\ueb31젒쮙\uec1e켐첉\ueb31젒쮙젬", fArr);
        float[] fArr2 = new float[3];
        fArr2[0] = 1.0f;
        fArr2[1 | 0] = 1.0f;
        fArr2[2] = 1.0f;
        float[] fArrA2 = a(jsonObject, "켐ꚯ\ueb84ꈲ\uea0aꈆ켐ꚯ켫ꈲ\uea0aꚥ", fArr2);
        float[] fArrA3 = a(jsonObject, "켐ﭝ\ueb11ￅ쮆\udbe6켐ﭝ켤ￅ쮆\udbd8켐ﭝ켧", (float[]) fArrA.clone());
        float[] fArr3 = new float[3];
        fArr3[0 | 0] = 0.0f;
        fArr3[1] = 0.0f;
        fArr3[2] = 0.0f;
        float[] fArrA4 = a(jsonObject, "켐퍬\ueb18ퟶ켣퍯켐퍬켧ퟶ켣ퟏ켐퍬켧ퟶ켣힕켐퍬\ueb35ퟶ켣흛", fArr3);
        float asFloat = !jsonObject.has("켐鞙\ueb31錇콴鍬켐鞙콴錇콴뜧켐鞙콱錇콴錷켐鞙콳") ? 0.0f : jsonObject.get("켐ᇙ\ueb31ᕏ\ueb36ᔬ켐ᇙ콴ᕏ\ueb36ㅧ켐ᇙ콱ᕏ\ueb36ᕷ켐ᇙ콳").getAsFloat();
        int i3 = (jsonObject.has("켐⌁\ueb3b➔켧➩켐⌁\ueb18➔켧λ켐⌁\ueb35➔켧λ") && jsonObject.get("켐叅\ueb3b块켢獛켐叅\ueb18块켢地켐叅\ueb35块켢地").getAsBoolean()) ? 1 : 0;
        ModelCube modelCube = new ModelCube(fArrA2[0], fArrA2[1], fArrA2[2]);
        modelCube.c = new ModelVector(-fArrA3[0], fArrA3[1], fArrA3[2]);
        modelCube.d = new ModelVector((float) Math.toRadians(-fArrA4[0]), (float) Math.toRadians(-fArrA4[1]), (float) Math.toRadians(fArrA4[2]));
        modelCube.e = asFloat;
        modelCube.f = Bool.from(i3);
        a(modelCube, fArrA, fArrA2, asFloat, Bool.from(i3), jsonObject, i, i2);
        return modelCube;
    }

    private static void a(ModelCube modelCube, float[] fArr, float[] fArr2, float f, boolean z, JsonObject jsonObject, int i, int i2) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = f2 - f;
        float f6 = f3 - f;
        float f7 = f4 - f;
        float f8 = fArr2[0] + (f * 2.0f);
        float f9 = fArr2[1] + (f * 2.0f);
        float f10 = fArr2[2] + (f * 2.0f);
        float asFloat = 0.0f;
        float asFloat2 = 0.0f;
        boolean z2 = false;
        JsonObject asJsonObject = null;
        if (jsonObject.has("沛⛿沦≤栱⛶")) {
            JsonElement jsonElement = jsonObject.get("沛┾沦↥䢽↙");
            if (jsonElement.isJsonArray()) {
                JsonArray asJsonArray = jsonElement.getAsJsonArray();
                asFloat = asJsonArray.get(0).getAsFloat();
                asFloat2 = asJsonArray.get(1).getAsFloat();
            } else if (jsonElement.isJsonObject()) {
                z2 = true;
                asJsonObject = jsonElement.getAsJsonObject();
            } else {
            }
        }
        float f11 = (-(f5 + f8)) / 16.0f;
        float f12 = f6 / 16.0f;
        float f13 = f7 / 16.0f;
        float f14 = (-f5) / 16.0f;
        float f15 = (f6 + f9) / 16.0f;
        float f16 = (f7 + f10) / 16.0f;
        if (z2) {
            if (asJsonObject != null) {
                modelCube.a[0] = a(asJsonObject, "沛푏沥탛䢰킵沛푏䢙탛䢰\uf4ff", f11, f12, f13, f11, f15, f16, -1.0f, 0.0f, 0.0f, i, i2);
                modelCube.a[1] = a(asJsonObject, "沛혪泶튾䢓틝沛혪䢙튾䢓혴", f14, f12, f13, f14, f15, f16, 1.0f, 0.0f, 0.0f, i, i2);
                modelCube.a[2] = a(asJsonObject, "沛㠲泲㲨没㰊沛㠲沥㲨没㠮", f11, f12, f13, f14, f12, f16, 0.0f, -1.0f, 0.0f, i, i2);
                modelCube.a[3] = a(asJsonObject, "沛紆沦禘栞称", f11, f15, f13, f14, f15, f16, 0.0f, 1.0f, 0.0f, i, i2);
                modelCube.a[4] = a(asJsonObject, "沛ᙐ䢴ወ泰㛪沛ᙐ䠅ወ泰ድ沛ᙐ䢰", f11, f12, f13, f14, f15, f13, 0.0f, 0.0f, -1.0f, i, i2);
                modelCube.a[5] = a(asJsonObject, "沛ⰰ䢙o沛ⰰ沦⢫泿ⰴ沛ⰰ䢰", f11, f12, f16, f14, f15, f16, 0.0f, 0.0f, 1.0f, i, i2);
                return;
            }
        } else if (b) {
            throw new IllegalAccessError();
        }
        float f17 = i;
        float f18 = i2;
        modelCube.a[0] = a(f11, f12, f13, f11, f15, f16, -1.0f, 0.0f, 0.0f, asFloat, asFloat2, f10, f9, f8, f17, f18, "沛\uea4a沥e沛\uea4a䢙t");
        modelCube.a[1] = a(f14, f12, f13, f14, f15, f16, 1.0f, 0.0f, 0.0f, asFloat, asFloat2, f10, f9, f8, f17, f18, "沛ꇥ泶ꕶ䢷ꇡ沛ꇥ䢙ꕶ䢷ꔝ");
        modelCube.a[2] = a(f11, f12, f13, f14, f12, f16, 0.0f, -1.0f, 0.0f, asFloat, asFloat2, f10, f9, f8, f17, f18, "沛㯋泲㽑栅㽮沛㯋沥㽑栅㽨");
        modelCube.a[3] = a(f11, f15, f13, f14, f15, f16, 0.0f, 1.0f, 0.0f, asFloat, asFloat2, f10, f9, f8, f17, f18, "沛疟沦焁䢋唖");
        modelCube.a[4] = a(f11, f12, f13, f14, f15, f13, 0.0f, 0.0f, -1.0f, asFloat, asFloat2, f10, f9, f8, f17, f18, "沛剸䢴囤沠嚄沛剸䠅囤沠噁沛剸䢰");
        modelCube.a[5] = a(f11, f12, f16, f14, f15, f16, 0.0f, 0.0f, 1.0f, asFloat, asFloat2, f10, f9, f8, f17, f18, "沛暐䢙戏䦋䘪沛暐沦戏䦋戵沛暐䢰");
    }

    private static ModelVertex a(JsonObject jsonObject, String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, int i2) {
        if (!jsonObject.has(str)) {
            return null;
        }
        JsonObject asJsonObject = jsonObject.getAsJsonObject(str);
        JsonArray asJsonArray = asJsonObject.getAsJsonArray("တ✿ၶ̨ၳ");
        JsonArray asJsonArray2 = asJsonObject.getAsJsonArray("တ孡ၶ罬ᒉ篶တ孡ᒌ罬ᒉ罚တ孡ၺ罬ᒉ罕တ孡㐹");
        return new ModelVertex(a(str, f, f2, f3, f4, f5, f6, asJsonArray.get(0).getAsFloat() / i, asJsonArray.get(1).getAsFloat() / i2, asJsonArray2.get(0).getAsFloat() / i, asJsonArray2.get(1).getAsFloat() / i2), f7, f8, f9);
    }

    private static ModelVertex a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, String str) {
        float f17;
        float f18;
        float f19;
        float f20;
        switch (str) {
            case "ot":
                f17 = ((f10 + f12) + f14) / f15;
                f18 = (f11 + f12) / f16;
                f19 = f14 / f15;
                f20 = f13 / f16;
                break;
            case "節管庀節管篈節":
                f17 = (((f10 + f12) + f14) + f12) / f15;
                f18 = (f11 + f12) / f16;
                f19 = f14 / f15;
                f20 = f13 / f16;
                break;
            case "랽럐럢랽럐랴":
                f17 = f10 / f15;
                f18 = (f11 + f12) / f16;
                f19 = f12 / f15;
                f20 = f13 / f16;
                break;
            case "秪禋岞秪禋崐":
                f17 = ((f10 + f12) + f14) / f15;
                f18 = (f11 + f12) / f16;
                f19 = f12 / f15;
                f20 = f13 / f16;
                break;
            case "防陝캺뉹":
                f17 = (f10 + f12) / f15;
                f18 = f11 / f16;
                f19 = f14 / f15;
                f20 = f12 / f16;
                break;
            case "⽎⼪⮯⽎⼪⮮":
                f17 = ((f10 + f12) + f14) / f15;
                f18 = f11 / f16;
                f19 = f14 / f15;
                f20 = f12 / f16;
                break;
            default:
                f17 = 0.0f;
                f18 = 0.0f;
                f19 = 0.0f;
                f20 = 0.0f;
                break;
        }
        return new ModelVertex(a(str, f, f2, f3, f4, f5, f6, f17, f18, f19, f20), f7, f8, f9);
    }

    private static ModelVertexUv[] a(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        ModelVertexUv[] modelVertexUvArr;
        float f11;
        float f12;
        modelVertexUvArr = new ModelVertexUv[4];
        f11 = f7 + f9;
        f12 = f8 + f10;
        switch (str) {
            case "햝ዶዋ헽㛘햝ዶዋ헽ዱ햝ዶ헻":
                modelVertexUvArr[0] = new ModelVertexUv(f4, f5, f3, f7, f8);
                modelVertexUvArr[1] = new ModelVertexUv(f, f5, f3, f11, f8);
                modelVertexUvArr[2] = new ModelVertexUv(f, f2, f3, f11, f12);
                modelVertexUvArr[3] = new ModelVertexUv(f4, f2, f3, f7, f12);
                break;
            case "햝匽匄헸卪햝匽匄헸眗햝匽헻":
                modelVertexUvArr[0] = new ModelVertexUv(f, f5, f6, f7, f8);
                modelVertexUvArr[1] = new ModelVertexUv(f4, f5, f6, f11, f8);
                modelVertexUvArr[2] = new ModelVertexUv(f4, f2, f6, f11, f12);
                modelVertexUvArr[3] = new ModelVertexUv(f, f2, f6, f7, f12);
                break;
            case "햝a햝t":
                modelVertexUvArr[0] = new ModelVertexUv(f4, f5, f6, f7, f8);
                modelVertexUvArr[1] = new ModelVertexUv(f4, f5, f3, f11, f8);
                modelVertexUvArr[2] = new ModelVertexUv(f4, f2, f3, f11, f12);
                modelVertexUvArr[3] = new ModelVertexUv(f4, f2, f6, f7, f12);
                break;
            case "햝?햦e햝?t":
                modelVertexUvArr[0] = new ModelVertexUv(f, f5, f3, f7, f8);
                modelVertexUvArr[1] = new ModelVertexUv(f, f5, f6, f11, f8);
                modelVertexUvArr[2] = new ModelVertexUv(f, f2, f6, f11, f12);
                modelVertexUvArr[3] = new ModelVertexUv(f, f2, f3, f7, f12);
                break;
            case "햝蚕蚡舰":
                modelVertexUvArr[0] = new ModelVertexUv(f, f5, f3, f7, f8);
                modelVertexUvArr[1] = new ModelVertexUv(f, f5, f6, f7, f12);
                modelVertexUvArr[2] = new ModelVertexUv(f4, f5, f6, f11, f12);
                modelVertexUvArr[3] = new ModelVertexUv(f4, f5, f3, f11, f8);
                break;
            case "햝繂繹향繀햝繂햦繹향竮":
                modelVertexUvArr[0] = new ModelVertexUv(f4, f2, f3, f7, f8);
                modelVertexUvArr[1] = new ModelVertexUv(f4, f2, f6, f7, f12);
                modelVertexUvArr[2] = new ModelVertexUv(f, f2, f6, f11, f12);
                modelVertexUvArr[3] = new ModelVertexUv(f, f2, f3, f11, f8);
                break;
        }
        return modelVertexUvArr;
    }

    private static float[] a(JsonObject jsonObject, String str, float[] fArr) {
        if (!jsonObject.has(str)) {
            return fArr;
        }
        JsonArray asJsonArray = jsonObject.getAsJsonArray(str);
        float[] fArr2 = new float[asJsonArray.size()];
        for (int i = 0; i < asJsonArray.size(); i++) {
            fArr2[i] = asJsonArray.get(i).getAsFloat();
        }
        return fArr2;
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
