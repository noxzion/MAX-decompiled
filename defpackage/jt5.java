package defpackage;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes.dex */
public final class jt5 implements h9e {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ jt5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.g9e
    public final void a(j9e j9eVar) {
        sz9 tabItem;
        Object obj;
        String str = null;
        switch (this.a) {
            case 0:
                View view = j9eVar.e;
                gda gdaVar = view instanceof gda ? (gda) view : null;
                if (gdaVar != null && (tabItem = gdaVar.getTabItem()) != null) {
                    str = tabItem.a;
                }
                ((a30) this.b).y0 = str;
                return;
            case 1:
                int i = 0;
                if (j9eVar.d > 0) {
                    NeuroAvatarsScreen neuroAvatarsScreen = (NeuroAvatarsScreen) this.b;
                    k77[] k77VarArr = NeuroAvatarsScreen.Q0;
                    neuroAvatarsScreen.l0().setExpanded(false);
                }
                NeuroAvatarsScreen neuroAvatarsScreen2 = (NeuroAvatarsScreen) this.b;
                k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
                rj9 rj9VarQ0 = neuroAvatarsScreen2.q0();
                int i2 = j9eVar.d;
                if (i2 == rj9VarQ0.Y) {
                    return;
                }
                Set setKeySet = ((Map) rj9VarQ0.C0.getValue()).keySet();
                boolean z = setKeySet instanceof List;
                if (z) {
                    obj = ((List) setKeySet).get(i2);
                } else {
                    v23 v23Var = new v23(i2);
                    if (!z) {
                        if (i2 < 0) {
                            v23Var.invoke(Integer.valueOf(i2));
                            throw null;
                        }
                        int i3 = 0;
                        for (Object obj2 : setKeySet) {
                            int i4 = i3 + 1;
                            if (i2 == i3) {
                                obj = obj2;
                            } else {
                                i3 = i4;
                            }
                        }
                        v23Var.invoke(Integer.valueOf(i2));
                        throw null;
                    }
                    List list = (List) setKeySet;
                    if (i2 < 0 || i2 >= list.size()) {
                        v23Var.invoke(Integer.valueOf(i2));
                        throw null;
                    }
                    obj = list.get(i2);
                }
                int iIntValue = ((Number) obj).intValue();
                Iterator it = ((List) rj9VarQ0.X.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                    } else if (((mi9) it.next()).c != iIntValue) {
                        i++;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                rj9VarQ0.Y = i2;
                rj9VarQ0.z0.g(new ni9(i2, numValueOf));
                return;
            case 2:
                ((ViewPager) this.b).setCurrentItem(j9eVar.d);
                return;
            default:
                ((ViewPager2) this.b).e(j9eVar.d, true);
                return;
        }
    }
}
