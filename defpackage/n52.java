package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.function.BiConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class n52 implements BiConsumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n52(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Long l = (Long) obj;
        switch (this.a) {
            case 0:
                i22 i22Var = (i22) obj2;
                if (((zb9) this.c).d(l.longValue())) {
                    ((ArrayList) this.b).add(i22Var);
                    break;
                }
                break;
            case 1:
                i22 i22Var2 = (i22) obj2;
                if (((Collection) this.c).contains(l)) {
                    ((ArrayList) this.b).add(i22Var2);
                    break;
                }
                break;
            default:
                tf3 tf3Var = (tf3) obj2;
                if (((Collection) this.c).contains(l)) {
                    ((Map) this.b).put(l, tf3Var);
                    break;
                }
                break;
        }
    }
}
