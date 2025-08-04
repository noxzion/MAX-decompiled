package defpackage;

import java.util.Comparator;
import one.me.devmenu.DevMenuScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class if4 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ i26 b;

    public /* synthetic */ if4(i26 i26Var, int i) {
        this.a = i;
        this.b = i26Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        i26 i26Var = this.b;
        switch (this.a) {
            case 0:
                int i = DevMenuScreen.x0;
                break;
        }
        return ((Number) i26Var.invoke(obj, obj2)).intValue();
    }
}
