package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class xh4 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ai4 b;

    public /* synthetic */ xh4(ai4 ai4Var, int i) {
        this.a = i;
        this.b = ai4Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new zh4(this.b);
            case 1:
                ai4 ai4Var = this.b;
                return ai4Var.a.n(ai4Var.f);
            case 2:
                ai4 ai4Var2 = this.b;
                return ai4Var2.a.n(ai4Var2.g);
            default:
                ai4 ai4Var3 = this.b;
                Map map = ai4Var3.h;
                if (map == null) {
                    return iw4.a;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ju7.S(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ai4Var3.a.n((sh4) entry.getValue()));
                }
                return linkedHashMap;
        }
    }

    public /* synthetic */ xh4(ai4 ai4Var, zh4 zh4Var) {
        this.a = 3;
        this.b = ai4Var;
    }
}
