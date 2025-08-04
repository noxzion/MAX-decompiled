package defpackage;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xdd extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ydd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xdd(ydd yddVar, Continuation continuation) {
        super(2, continuation);
        this.Z = yddVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xdd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xdd xddVar = new xdd(this.Z, continuation);
        xddVar.Y = obj;
        return xddVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        ydd yddVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            if (((zy9) yddVar.b.getValue()).d() && n1g.A(ou3Var2)) {
                this.Y = ou3Var2;
                this.X = 1;
                Object objF = n1g.f(new vdd(yddVar, null), this);
                if (objF == pu3Var) {
                    return pu3Var;
                }
                obj = objF;
                ou3Var = ou3Var2;
            }
            return jueVar;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ou3Var = (ou3) this.Y;
        wx3.H(obj);
        List<sdd> list = (List) obj;
        n1g.k(ou3Var);
        if (!list.isEmpty()) {
            Context context = yddVar.a;
            context.getClass();
            if (Build.VERSION.SDK_INT <= 32) {
                ArrayList arrayList = new ArrayList(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((sdd) it.next()).getClass();
                }
                list = arrayList;
            }
            ArrayList arrayList2 = new ArrayList(list.size());
            for (sdd sddVar : list) {
                sddVar.getClass();
                ShortcutInfo.Builder intents = new ShortcutInfo.Builder(sddVar.a, sddVar.b).setShortLabel(sddVar.d).setIntents(sddVar.c);
                IconCompat iconCompat = sddVar.f;
                if (iconCompat != null) {
                    intents.setIcon(zn6.d(iconCompat, sddVar.a));
                }
                if (!TextUtils.isEmpty(sddVar.e)) {
                    intents.setLongLabel(sddVar.e);
                }
                if (!TextUtils.isEmpty(null)) {
                    intents.setDisabledMessage(null);
                }
                bs bsVar = sddVar.g;
                if (bsVar != null) {
                    intents.setCategories(bsVar);
                }
                intents.setRank(0);
                int i2 = Build.VERSION.SDK_INT;
                wm7 wm7Var = sddVar.h;
                if (wm7Var != null) {
                    intents.setLocusId(wm7Var.b);
                }
                intents.setLongLived(sddVar.i);
                if (i2 >= 33) {
                    br4.c(intents);
                }
                arrayList2.add(intents.build());
            }
            if (((ShortcutManager) context.getSystemService(ShortcutManager.class)).setDynamicShortcuts(arrayList2)) {
                udd.E(context).getClass();
                udd.E(context).getClass();
                Iterator it2 = ((ArrayList) udd.D(context)).iterator();
                if (it2.hasNext()) {
                    hr1.r(it2.next());
                    throw null;
                }
            }
        } else {
            yddVar.c();
        }
        return jueVar;
    }
}
