package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomappbar.BottomAppBar$Behavior;
import java.util.List;
import one.me.chatscreen.ChatScreen;
import one.me.profile.ProfileScreen;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;
import one.me.webapp.rootscreen.WebAppRootScreen;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class mp0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mp0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        f5f videoLayoutUpdatesController;
        Object value;
        switch (this.a) {
            case 0:
                ((BottomAppBar$Behavior) this.b).getClass();
                throw null;
            case 1:
                view.removeOnLayoutChangeListener(this);
                zj1 zj1Var = (zj1) this.b;
                zj1Var.A(zj1Var.U0);
                return;
            case 2:
                view.removeOnLayoutChangeListener(this);
                sm1 sm1Var = (sm1) this.b;
                sm1Var.L(sm1Var.j1);
                return;
            case 3:
                an1 an1Var = (an1) this.b;
                if (an1Var.c == null || (videoLayoutUpdatesController = an1Var.getVideoLayoutUpdatesController()) == null) {
                    return;
                }
                videoLayoutUpdatesController.a(an1Var, an1Var.z0);
                return;
            case 4:
                view.removeOnLayoutChangeListener(this);
                k77[] k77VarArr = ChatScreen.n1;
                ChatScreen chatScreen = (ChatScreen) this.b;
                if (tge.c(chatScreen.J0().getTitle())) {
                    ChatScreen.u0(chatScreen, chatScreen.J0(), true);
                    return;
                }
                return;
            case 5:
                view.removeOnLayoutChangeListener(this);
                uq8 uq8Var = (uq8) this.b;
                ViewGroup viewGroup = (ViewGroup) uq8Var.b;
                if (viewGroup == null) {
                    viewGroup = null;
                }
                int iP = me4.p(10, dh4.c().getDisplayMetrics().density, viewGroup.getMeasuredWidth()) - uq8Var.L();
                int i9 = iP >= 0 ? iP : 0;
                ViewGroup viewGroup2 = (ViewGroup) uq8Var.b;
                x87.I(i9, uq8Var.Q(), viewGroup2 != null ? viewGroup2 : null);
                return;
            case 6:
                view.removeOnLayoutChangeListener(this);
                String str = ((f29) this.b).f;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, us8.i(((f29) this.b).b.c, "Scroll: Highlighted from args message with id="), null);
                }
                f29 f29Var = (f29) this.b;
                nx8 nx8Var = f29Var.e;
                long j = f29Var.b.c;
                List list = ((f29) this.b).b.d;
                grd grdVar = nx8Var.o;
                do {
                    value = grdVar.getValue();
                } while (!grdVar.b(value, new fg6(j, list)));
                return;
            case 7:
                view.removeOnLayoutChangeListener(this);
                x2a x2aVar = (x2a) this.b;
                x2aVar.getEditText().getHitRect(x2aVar.E0);
                Rect rect = x2aVar.F0;
                rect.set(x2aVar.E0);
                rect.left = rect.right;
                rect.right = x2aVar.getRight();
                return;
            case 8:
                view.removeOnLayoutChangeListener(this);
                ((raa) this.b).K0.start();
                return;
            case 9:
                nea.e((nea) this.b);
                return;
            case 10:
                view.removeOnLayoutChangeListener(this);
                k77[] k77VarArr2 = ProfileScreen.H0;
                ProfileScreen profileScreen = (ProfileScreen) this.b;
                if (tge.c(profileScreen.o0().getTitle())) {
                    ProfileScreen.l0(profileScreen, profileScreen.o0(), true);
                    return;
                }
                return;
            case 11:
                view.removeOnLayoutChangeListener(this);
                k77[] k77VarArr3 = RecordControlsWidget.m1;
                ((RecordControlsWidget) this.b).S0();
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                view.removeOnLayoutChangeListener(this);
                ((s16) this.b).invoke();
                return;
            case 13:
                ((tsc) this.b).adjustDropDownSizeAndPosition();
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                fme fmeVar = (fme) this.b;
                fmeVar.getClass();
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                fmeVar.Z0 = iArr[0];
                view.getWindowVisibleDisplayFrame(fmeVar.S0);
                return;
            default:
                view.removeOnLayoutChangeListener(this);
                k77[] k77VarArr4 = WebAppRootScreen.K0;
                WebAppRootScreen webAppRootScreen = (WebAppRootScreen) this.b;
                if (tge.c(webAppRootScreen.x0().getTitle())) {
                    WebAppRootScreen.C0(webAppRootScreen.x0(), true);
                    return;
                }
                return;
        }
    }
}
