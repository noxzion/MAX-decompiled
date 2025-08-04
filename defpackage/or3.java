package defpackage;

import android.util.Log;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.calls.ui.ui.incoming.CallIncomingScreen;
import one.me.login.inputname.InputNameScreen;
import one.me.profile.screens.members.ChatMembersScreen;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.sdk.arch.Widget;
import one.me.startconversation.StartConversationScreen;

/* loaded from: classes.dex */
public final class or3 extends ww9 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ or3(int i, Object obj) {
        super(false);
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.ww9
    public void a() {
        switch (this.d) {
            case 5:
                boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
                c cVar = (c) this.e;
                if (zIsLoggable) {
                    Objects.toString(cVar);
                }
                hd0 hd0Var = cVar.h;
                if (hd0Var != null) {
                    hd0Var.r = false;
                    oc4 oc4Var = new oc4(24, cVar);
                    if (hd0Var.p == null) {
                        hd0Var.p = new ArrayList();
                    }
                    hd0Var.p.add(oc4Var);
                    cVar.h.d(false);
                    cVar.A(true);
                    cVar.F();
                }
                cVar.h = null;
                break;
        }
    }

    @Override // defpackage.ww9
    public final void b() {
        grd grdVar;
        Object value;
        Object obj = this.e;
        switch (this.d) {
            case 0:
                rr3 rr3Var = (rr3) obj;
                if (rr3Var.router.i().m()) {
                    return;
                }
                f(false);
                rr3Var.getOnBackPressedDispatcher().d();
                if (rr3Var.isBeingDestroyed) {
                    return;
                }
                f(true);
                return;
            case 1:
                mk9 mk9Var = CallIncomingScreen.Z;
                p71 p71VarL0 = ((CallIncomingScreen) obj).l0();
                do {
                    grdVar = p71VarL0.x0;
                    value = grdVar.getValue();
                } while (!grdVar.b(value, new m71(false)));
                return;
            case 2:
                ((w71) obj).h();
                return;
            case 3:
                smc smcVar = CallScreen.T0;
                ((CallScreen) obj).p0(false);
                return;
            case 4:
                k77[] k77VarArr = ChatMembersScreen.y0;
                ChatMembersScreen chatMembersScreen = (ChatMembersScreen) obj;
                if (chatMembersScreen.n0().r()) {
                    chatMembersScreen.n0().q();
                    return;
                } else {
                    chatMembersScreen.getRouter().C();
                    return;
                }
            case 5:
                c cVar = (c) obj;
                if (Log.isLoggable("FragmentManager", 3)) {
                    Objects.toString(cVar);
                }
                cVar.A(true);
                hd0 hd0Var = cVar.h;
                or3 or3Var = cVar.i;
                if (hd0Var == null) {
                    if (or3Var.a) {
                        cVar.T();
                        return;
                    } else {
                        cVar.g.d();
                        return;
                    }
                }
                ArrayList arrayList = cVar.n;
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(c.G(cVar.h));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        hr1.r(it.next());
                        Iterator it2 = linkedHashSet.iterator();
                        if (it2.hasNext()) {
                            throw null;
                        }
                    }
                }
                Iterator it3 = cVar.h.a.iterator();
                while (it3.hasNext()) {
                    a aVar = ((dy5) it3.next()).b;
                    if (aVar != null) {
                        aVar.C0 = false;
                    }
                }
                Iterator it4 = cVar.f(new ArrayList(Collections.singletonList(cVar.h)), 0, 1).iterator();
                while (it4.hasNext()) {
                    xa4 xa4Var = (xa4) it4.next();
                    ArrayList arrayList2 = xa4Var.c;
                    xa4Var.j(arrayList2);
                    xa4Var.c(arrayList2);
                }
                Iterator it5 = cVar.h.a.iterator();
                while (it5.hasNext()) {
                    a aVar2 = ((dy5) it5.next()).b;
                    if (aVar2 != null && aVar2.X0 == null) {
                        cVar.g(aVar2).k();
                    }
                }
                cVar.h = null;
                cVar.l0();
                if (Log.isLoggable("FragmentManager", 3)) {
                    boolean z = or3Var.a;
                    cVar.toString();
                    return;
                }
                return;
            case 6:
                k77[] k77VarArr2 = InputNameScreen.F0;
                ((InputNameScreen) obj).q0();
                return;
            case 7:
                ((u16) obj).invoke(this);
                return;
            case 8:
                k77[] k77VarArr3 = ProfileEditAdminPermissionsWidget.B0;
                ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget = (ProfileEditAdminPermissionsWidget) obj;
                int iOrdinal = profileEditAdminPermissionsWidget.m0().ordinal();
                if (iOrdinal == 0) {
                    profileEditAdminPermissionsWidget.getRouter().C();
                    return;
                } else {
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    profileEditAdminPermissionsWidget.n0().x();
                    return;
                }
            case 9:
                ((mrc) obj).q();
                return;
            default:
                k77[] k77VarArr4 = StartConversationScreen.L0;
                StartConversationScreen startConversationScreen = (StartConversationScreen) obj;
                startConversationScreen.getClass();
                raa searchView = ((nea) startConversationScreen.y0.T0(startConversationScreen, StartConversationScreen.L0[4])).getSearchView();
                if (searchView != null) {
                    searchView.b();
                    return;
                }
                return;
        }
    }

    @Override // defpackage.ww9
    public void c(gd0 gd0Var) {
        switch (this.d) {
            case 5:
                boolean zIsLoggable = Log.isLoggable("FragmentManager", 2);
                c cVar = (c) this.e;
                if (zIsLoggable) {
                    Objects.toString(cVar);
                }
                if (cVar.h != null) {
                    Iterator it = cVar.f(new ArrayList(Collections.singletonList(cVar.h)), 0, 1).iterator();
                    while (it.hasNext()) {
                        ArrayList arrayList = ((xa4) it.next()).c;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            u23.K(((jmd) it2.next()).k, arrayList2);
                        }
                        List listS0 = o23.s0(o23.w0(arrayList2));
                        int size = listS0.size();
                        for (int i = 0; i < size; i++) {
                            ((imd) listS0.get(i)).c(gd0Var);
                        }
                    }
                    Iterator it3 = cVar.n.iterator();
                    if (it3.hasNext()) {
                        hr1.r(it3.next());
                        throw null;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.ww9
    public void d() {
        switch (this.d) {
            case 5:
                boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
                c cVar = (c) this.e;
                if (zIsLoggable) {
                    Objects.toString(cVar);
                }
                cVar.x();
                cVar.y(new ux5(cVar), false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ or3(Widget widget, int i) {
        super(true);
        this.d = i;
        this.e = widget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or3(StartConversationScreen startConversationScreen, boolean z) {
        super(z);
        this.d = 10;
        this.e = startConversationScreen;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or3(boolean z, u16 u16Var) {
        super(z);
        this.d = 7;
        this.e = u16Var;
    }
}
