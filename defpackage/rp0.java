package defpackage;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Symbol;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.profile.ProfileScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class rp0 implements k26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rp0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, final Object obj3) {
        int i;
        Object next;
        switch (this.a) {
            case 0:
                ImageView imageView = (ImageView) obj;
                ((Boolean) obj2).getClass();
                pda pdaVar = (pda) obj3;
                int iT = hr1.t(((sp0) this.b).N0);
                if (iT == 0) {
                    pdaVar.getIcon().a.a.getClass();
                    i = -16745729;
                } else {
                    if (iT != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = pdaVar.getIcon().a.a.a;
                }
                imageView.setImageTintList(ColorStateList.valueOf(i));
                return jue.a;
            case 1:
                final zvc zvcVar = (zvc) obj;
                final us0 us0Var = (us0) this.b;
                return new k26() { // from class: ns0
                    @Override // defpackage.k26
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        Symbol symbol = ws0.l;
                        Object obj7 = obj3;
                        if (obj7 != symbol) {
                            OnUndeliveredElementKt.callUndeliveredElement(us0Var.b, obj7, ((yvc) zvcVar).a);
                        }
                        return jue.a;
                    }
                };
            case 2:
                ((u16) this.b).invoke((Throwable) obj);
                return jue.a;
            case 3:
                MessagesListWidget messagesListWidget = (MessagesListWidget) this.b;
                long jLongValue = ((Long) obj).longValue();
                ryb rybVar = (ryb) obj2;
                View view = (View) obj3;
                vzb vzbVar = messagesListWidget.a1;
                if (vzbVar != null) {
                    Iterator it = vzbVar.e.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            szb szbVar = (szb) next;
                            if (szbVar.a != jLongValue || !hhd.f(szbVar.c, rybVar)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    szb szbVar2 = (szb) next;
                    if (szbVar2 == null) {
                        String str = vzbVar.d;
                        fn6 fn6Var = udd.e;
                        if (fn6Var != null && fn6Var.c()) {
                            fn6Var.d(tn7.X, str, "Can't play reaction effect because don't have state, reaction:" + ((Object) rybVar) + ", l:" + jLongValue, null);
                        }
                    } else {
                        b7c b7cVarN = vzbVar.a.N(szbVar2.a);
                        if (vzbVar.f(b7cVarN != null ? b7cVarN.h() : -1)) {
                            String str2 = vzbVar.d;
                            fn6 fn6Var2 = udd.e;
                            if (fn6Var2 != null && fn6Var2.c()) {
                                fn6Var2.d(tn7.X, str2, "Make reaction effect pending, reaction:" + ((Object) rybVar) + ", msgId:" + jLongValue, null);
                            }
                            vzbVar.f.add(Long.valueOf(szbVar2.a));
                        } else {
                            vzbVar.f.remove(Long.valueOf(szbVar2.a));
                            vzbVar.e.remove(szbVar2);
                            View view2 = b7cVarN.a;
                            afa.a(view2, new zme(view2, vzbVar, view, szbVar2, rybVar, jLongValue));
                        }
                    }
                }
                return jue.a;
            case 4:
                nsf nsfVar = (nsf) obj2;
                k77[] k77VarArr = ProfileScreen.H0;
                ProfileScreen profileScreen = (ProfileScreen) this.b;
                profileScreen.getClass();
                fm fmVar = (fm) profileScreen.X.T0(profileScreen, ProfileScreen.H0[0]);
                fmVar.setPadding(fmVar.getPaddingLeft(), a24.X(4 * dh4.c().getDisplayMetrics().density), fmVar.getPaddingRight(), fmVar.getPaddingBottom());
                return nsfVar;
            default:
                ((gxc) this.b).c();
                return jue.a;
        }
    }
}
