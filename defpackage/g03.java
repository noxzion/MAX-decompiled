package defpackage;

import java.util.Map;
import java.util.function.BiConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class g03 implements BiConsumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map b;

    public /* synthetic */ g03(int i, Map map) {
        this.a = i;
        this.b = map;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        String str = (String) obj;
        switch (this.a) {
            case 0:
                if (str.startsWith("app.pin") && (obj2 instanceof String)) {
                    this.b.put(str, (String) obj2);
                    break;
                }
                break;
            default:
                lm3 lm3Var = (lm3) obj2;
                lm3Var.getClass();
                ht7 ht7Var = new ht7();
                ht7Var.put("firstName", lm3Var.a);
                String str2 = lm3Var.b;
                if (str2 != null && str2.length() != 0) {
                    ht7Var.put("lastName", str2);
                }
                this.b.put(str, ht7Var.b());
                break;
        }
    }
}
