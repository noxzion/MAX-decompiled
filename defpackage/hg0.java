package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chats.tab.ChatsTabWidget;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.profile.screens.avatars.ContactAvatarsScreen;
import one.me.profile.screens.media.ChatMediaTabWidget;

/* loaded from: classes.dex */
public final class hg0 extends qbf {
    public final /* synthetic */ int a;
    public final Object b;

    public hg0() {
        this.a = 5;
        this.b = new ArrayList(3);
    }

    @Override // defpackage.qbf
    public void a(int i) {
        switch (this.a) {
            case 5:
                try {
                    Iterator it = ((ArrayList) this.b).iterator();
                    while (it.hasNext()) {
                        ((qbf) it.next()).a(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            case 8:
                ((mu7) this.b).b(false);
                return;
            default:
                return;
        }
    }

    @Override // defpackage.qbf
    public void b(int i, float f, int i2) {
        switch (this.a) {
            case 5:
                try {
                    Iterator it = ((ArrayList) this.b).iterator();
                    while (it.hasNext()) {
                        ((qbf) it.next()).b(i, f, i2);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                return;
        }
    }

    @Override // defpackage.qbf
    public final void c(int i) {
        int i2;
        final View[] viewArr;
        final View[] viewArr2;
        final int i3 = 0;
        final int i4 = 1;
        switch (this.a) {
            case 0:
                ig0 ig0Var = (ig0) this.b;
                un3 un3Var = (un3) ig0Var.K0.o.f.get(i);
                int iR = xs7.R(un3Var.a);
                switch (hr1.t(un3Var.a)) {
                    case 0:
                        i2 = 3;
                        break;
                    case 1:
                    case 4:
                    case 6:
                        i2 = 1;
                        break;
                    case 2:
                    case 3:
                    case 5:
                        i2 = 2;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                int i5 = ig0Var.K0.j() == 1 ? 2 : 1;
                gg0 gg0Var = ig0Var.J0;
                Integer numD = ((xg9) gg0Var.c.getValue()).d();
                if (numD != null) {
                    int iIntValue = numD.intValue();
                    long jD = ((i03) ((f03) gg0Var.a.getValue())).D();
                    int iT = hr1.t(i5) + us8.h(i2, ((hr1.t(iR) * 961) + iIntValue) * 31, 31);
                    int iT2 = hr1.t(iR);
                    if (iT2 == 0) {
                        sb9 sb9Var = gg0Var.e;
                        int iB = sb9Var.b(iT);
                        if ((iB >= 0 ? sb9Var.c[iB] : -1L) == jD) {
                            return;
                        } else {
                            sb9Var.d(iT, jD);
                        }
                    } else if (iT2 == 1) {
                        sb9 sb9Var2 = gg0Var.d;
                        int iB2 = sb9Var2.b(iT);
                        if ((iB2 >= 0 ? sb9Var2.c[iB2] : -1L) == jD) {
                            return;
                        } else {
                            sb9Var2.d(iT, jD);
                        }
                    } else {
                        if (iT2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        sb9 sb9Var3 = gg0Var.f;
                        int iB3 = sb9Var3.b(iT);
                        if ((iB3 >= 0 ? sb9Var3.c[iB3] : -1L) == jD) {
                            return;
                        } else {
                            sb9Var3.d(iT, jD);
                        }
                    }
                    gg0Var.b("showed", jD, iR, iIntValue, i2, i5);
                    return;
                }
                return;
            case 1:
                r51.w((r51) this.b, i);
                return;
            case 2:
                ChatMediaTabWidget chatMediaTabWidget = (ChatMediaTabWidget) this.b;
                xg9.g((xg9) chatMediaTabWidget.c.getValue(), ChatMediaTabWidget.l0(chatMediaTabWidget));
                return;
            case 3:
                k77[] k77VarArr = ChatMediaViewerScreen.O0;
                ah2 ah2VarB0 = ((ChatMediaViewerScreen) this.b).B0();
                ah2VarB0.e1.o1(ah2VarB0, ah2.h1[1], xs7.D(ah2VarB0.a, ((n3a) ah2VarB0.x0).a(), ru3.b, new ig2(ah2VarB0, i, null)));
                return;
            case 4:
                ChatsTabWidget chatsTabWidget = (ChatsTabWidget) this.b;
                k77[] k77VarArr2 = ChatsTabWidget.F0;
                if (((Number) chatsTabWidget.o0().z0.a.getValue()).intValue() != i) {
                    String str = ((ChatsTabWidget) this.b).b;
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.X, str, wn6.h(i, "ONEME-6453|chats_list_lf | tabs page selected, pos:"), null);
                    }
                    eja ejaVarQ0 = ((ChatsTabWidget) this.b).q0();
                    ((xg9) ((ChatsTabWidget) this.b).z0.getValue()).f(mnc.CHATS_LIST_TAB, new eja(ejaVarQ0.a, 3, ejaVarQ0.c, ejaVarQ0.d));
                    ((ChatsTabWidget) this.b).p0(i);
                }
                ((ChatsTabWidget) this.b).o0().y0.m(null, Integer.valueOf(i));
                return;
            case 5:
                try {
                    Iterator it = ((ArrayList) this.b).iterator();
                    while (it.hasNext()) {
                        ((qbf) it.next()).c(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            case 6:
                ContactAvatarsScreen.t0((ContactAvatarsScreen) this.b, i);
                return;
            case 7:
                lx3 lx3Var = (lx3) this.b;
                sgc sgcVar = (sgc) lx3Var.w0.get(i);
                int i6 = lx3Var.x0;
                if (i != i6) {
                    sgc sgcVar2 = (sgc) lx3Var.w0.get(i6);
                    if (sgcVar2 != null) {
                        Iterator it2 = sgcVar2.e().iterator();
                        while (it2.hasNext()) {
                            ((vgc) it2.next()).a.setOptionsMenuHidden(true);
                        }
                    }
                    if (sgcVar != null) {
                        Iterator it3 = sgcVar.e().iterator();
                        while (it3.hasNext()) {
                            ((vgc) it3.next()).a.setOptionsMenuHidden(false);
                        }
                    }
                    lx3Var.x0 = i;
                    return;
                }
                return;
            case 8:
                ((mu7) this.b).b(false);
                return;
            case 9:
                MediaKeyboardWidget mediaKeyboardWidget = (MediaKeyboardWidget) this.b;
                l87 l87Var = (l87) o23.Y(i, mediaKeyboardWidget.A0.a);
                if (l87Var != null) {
                    u68 u68Var = (u68) mediaKeyboardWidget.c.getValue();
                    u68Var.getClass();
                    taf.o(u68Var.X, new p68(l87Var));
                    l87 l87Var2 = l87.Z;
                    n0c n0cVar = mediaKeyboardWidget.y0;
                    n0c n0cVar2 = mediaKeyboardWidget.w0;
                    n0c n0cVar3 = mediaKeyboardWidget.x0;
                    if (l87Var == l87Var2) {
                        k77[] k77VarArr3 = MediaKeyboardWidget.G0;
                        viewArr = new View[]{(View) n0cVar3.T0(mediaKeyboardWidget, k77VarArr3[6])};
                        viewArr2 = new View[]{(View) n0cVar2.T0(mediaKeyboardWidget, k77VarArr3[5]), (View) n0cVar.T0(mediaKeyboardWidget, k77VarArr3[7])};
                    } else {
                        k77[] k77VarArr4 = MediaKeyboardWidget.G0;
                        viewArr = new View[]{(View) n0cVar2.T0(mediaKeyboardWidget, k77VarArr4[5]), (View) n0cVar.T0(mediaKeyboardWidget, k77VarArr4[7])};
                        viewArr2 = new View[]{(View) n0cVar3.T0(mediaKeyboardWidget, k77VarArr4[6])};
                    }
                    AnimatorSet animatorSet = mediaKeyboardWidget.F0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new yl(valueAnimatorOfFloat, 4, viewArr));
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat2.addUpdateListener(new yl(valueAnimatorOfFloat2, 4, viewArr2));
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                    animatorSet2.addListener(new fh(animatorSet2, new s16() { // from class: b78
                        @Override // defpackage.s16
                        public final Object invoke() {
                            jue jueVar = jue.a;
                            View[] viewArr3 = viewArr;
                            switch (i3) {
                                case 0:
                                    k77[] k77VarArr5 = MediaKeyboardWidget.G0;
                                    for (View view : viewArr3) {
                                        view.setVisibility(0);
                                    }
                                    break;
                                default:
                                    k77[] k77VarArr6 = MediaKeyboardWidget.G0;
                                    for (View view2 : viewArr3) {
                                        view2.setVisibility(8);
                                    }
                                    break;
                            }
                            return jueVar;
                        }
                    }, 1));
                    animatorSet2.addListener(new fh(animatorSet2, new s16() { // from class: b78
                        @Override // defpackage.s16
                        public final Object invoke() {
                            jue jueVar = jue.a;
                            View[] viewArr3 = viewArr2;
                            switch (i4) {
                                case 0:
                                    k77[] k77VarArr5 = MediaKeyboardWidget.G0;
                                    for (View view : viewArr3) {
                                        view.setVisibility(0);
                                    }
                                    break;
                                default:
                                    k77[] k77VarArr6 = MediaKeyboardWidget.G0;
                                    for (View view2 : viewArr3) {
                                        view2.setVisibility(8);
                                    }
                                    break;
                            }
                            return jueVar;
                        }
                    }, 0));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    mediaKeyboardWidget.F0 = animatorSet2;
                }
                mediaKeyboardWidget.n0().post(new eq6(8, mediaKeyboardWidget));
                return;
            default:
                lx3 lx3Var2 = (lx3) this.b;
                sgc sgcVar3 = (sgc) lx3Var2.w0.get(i);
                int i7 = lx3Var2.x0;
                if (i != i7) {
                    sgc sgcVar4 = (sgc) lx3Var2.w0.get(i7);
                    if (sgcVar4 != null) {
                        Iterator it4 = sgcVar4.e().iterator();
                        while (it4.hasNext()) {
                            ((vgc) it4.next()).a.setOptionsMenuHidden(true);
                        }
                    }
                    if (sgcVar3 != null) {
                        Iterator it5 = sgcVar3.e().iterator();
                        while (it5.hasNext()) {
                            ((vgc) it5.next()).a.setOptionsMenuHidden(false);
                        }
                    }
                    lx3Var2.x0 = i;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hg0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
