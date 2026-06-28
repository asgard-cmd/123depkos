package pulse.cosmetic;

import ru.pulse.Pulse;

public class CosmeticModelLoader {
    public static int a;
    public static boolean b;

    public ModelDefinition a(CosmeticModel cosmeticModel) {
        try {
            String strD = cosmeticModel.d();
            if (strD == null) {

                Pulse.getLOGGER().error("뇅ॺ뇱o뇅ී뇵\u0de4땐ॲ뇅ॺ뇴\u0de4땐ො뇅ී뇵\u0de4땐⣂뇅ॺ뇽\u0de4땐।뇅ॺ门\u0de4땐අ뇅ී뇵\u0de4땐ඏ뇅ॺ뇰\u0de4땐⧮뇅ॺ뇱\u0de4땑\u0d45뇅ॺ뇴\u0de4땐ඊ뇅ॺ뇴\u0de4땐ෑ뇅ॺ뇺a뇅ॺ놥\u0de4땐අ뇅ॺ门\u0de4땑\u0d45뇅ॺ闗o뇅ॺ闪\u0de4땑\u0d45뇅ॺ闬o뇅ॺ闯\u0de4땐⣂뇅ॺ门\u0de4땐ॴ뇅ॺ镚\u0de4땐ॣ뇅ී闌\u0de4땑\u0d45" + cosmeticModel.a());
                return null;
            }
            ModelDefinition modelDefinitionA = BedrockModelParser.a(strD);
            if (modelDefinitionA == null) {

                Pulse.getLOGGER().error("뇅礇땑綞땑夅뇅礇镚綞땑妏뇅礇门綞땑綥뇅綮뇵綞땑緵뇅礇뇽綞땐妙뇅礇问綞땑夅뇅礇闪綞땑緰뇅礇门綞땐妙뇅礇땐綞땑綣뇅礇뇽綞땑礍뇅礇뇽綞땑綥뇅礇门綞땑妏뇅綮뇵綞땑綦뇅礇뇽綞땑妓뇅綮闌綞땐妙" + cosmeticModel.a());
                return null;
            }
            Pulse.getLOGGER().info("뇅酮뇰闹闖酵뇅酮闬闹闖闈뇅酮门闹闖閖뇅酮闯闹闖酦뇅酮闫闹闖酬뇅酮뇺闹闖냖뇅闇뇵闹闖酰뇅酮뇴闹闖闆뇅酮闯闹闖镐뇅酮闐闹闗酠뇅酮뇼闹闖闇뇅酮闐闹闖镐뇅酮뇺闹闗酠뇅酮闗闹闖闇뇅酮闪闹闗閔뇅闇뇵" + cosmeticModel.a() + "뇅ꋊ뇵ꋷ闌ꉝ뇅ꙣ놥ꋷ놯ꊓ뇅ꙣ뇹ꋷ놯ꋌ뇅ꙣ闯ꋷ闌ꙺ뇅ꋊ뇵" + modelDefinitionA.a.size() + "뇅髮镚");
            return modelDefinitionA;
        } catch (Exception e) {

            Pulse.getLOGGER().error("뇅㰸땒㢥놠㰲뇅㰸闪㢥놠ᶀ뇅㰸闪㢥뇰㰠뇅㰸问㢥놠㰡뇅㰸闪㢥놠㠆뇅㰸镚㢥놠㣇뇅㰸闖㢥뇰㰠뇅㰸뇼㢥놠ᶀ뇅㰸闐㢥놠㣀뇅㰸뇺㢥뇰㰠뇅㰸闗㢥놠ᶀ뇅㰸闪㢥뇰㰺뇅㢑뇵" + cosmeticModel.a(), e);
            return null;
        }
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
