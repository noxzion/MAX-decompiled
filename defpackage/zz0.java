package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes.dex */
public final class zz0 extends ConstraintLayout {
    public static final /* synthetic */ int W0 = 0;
    public final t97 K0;
    public final t97 L0;
    public final dgc M0;
    public final dgc N0;
    public final dgc O0;
    public final dgc P0;
    public e01 Q0;
    public hy7 R0;
    public hy7 S0;
    public l31 T0;
    public jme U0;
    public final t97 V0;

    public zz0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K0 = ez3.O(3, new m(25));
        this.L0 = ez3.O(3, new m(26));
        this.V0 = ez3.O(3, new c6(15, this));
        setLayoutParams(new re3(0, -2));
        View view = new View(context);
        view.setId(uob.call_bottom_panel_background);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(getBgRadius(), null, null));
        shapeDrawable.getPaint().setColor(Color.parseColor("#5F2D2D31"));
        view.setBackground(shapeDrawable);
        addView(view, -1, a24.X(76 * dh4.c().getDisplayMetrics().density));
        dgc dgcVar = new dgc(context, null);
        dgcVar.setId(uob.call_dinamic);
        dgcVar.setListener(new j9(this, 6, dgcVar));
        float f = 50;
        dgcVar.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        dgcVar.setButtonPadding(a24.X(3 * dh4.c().getDisplayMetrics().density));
        this.M0 = dgcVar;
        addView(dgcVar);
        dgc dgcVar2 = new dgc(context, null);
        dgcVar2.setId(uob.call_microphone);
        dgcVar2.y(phc.E0, -855638017);
        final int i = 0;
        dgcVar2.setListener(new agc(this) { // from class: yz0
            public final /* synthetic */ zz0 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                hy7 hy7Var = hy7.b;
                hy7 hy7Var2 = hy7.a;
                hy7 hy7Var3 = hy7.c;
                hy7 hy7Var4 = hy7.o;
                hy7 hy7Var5 = hy7.X;
                zz0 zz0Var = this.b;
                switch (i) {
                    case 0:
                        hy7 hy7Var6 = zz0Var.R0;
                        if (hy7Var6 == null || (e01Var = zz0Var.Q0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 2) {
                                hy7Var = hy7Var3;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var4;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var5;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 1:
                        hy7 hy7Var7 = zz0Var.S0;
                        if (hy7Var7 == null || (e01Var2 = zz0Var.Q0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 2) {
                                hy7Var = hy7Var3;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var4;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var5;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 2:
                        zz0.w(zz0Var);
                        return;
                    default:
                        e01 e01Var3 = zz0Var.Q0;
                        if (e01Var3 != null) {
                            ((lv1) e01Var3).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar2.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        float f2 = 4;
        dgcVar2.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f2));
        this.N0 = dgcVar2;
        addView(dgcVar2);
        dgc dgcVar3 = new dgc(context, null);
        dgcVar3.setId(uob.call_video);
        dgcVar3.y(phc.R0, -855638017);
        final int i2 = 1;
        dgcVar3.setListener(new agc(this) { // from class: yz0
            public final /* synthetic */ zz0 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                hy7 hy7Var = hy7.b;
                hy7 hy7Var2 = hy7.a;
                hy7 hy7Var3 = hy7.c;
                hy7 hy7Var4 = hy7.o;
                hy7 hy7Var5 = hy7.X;
                zz0 zz0Var = this.b;
                switch (i2) {
                    case 0:
                        hy7 hy7Var6 = zz0Var.R0;
                        if (hy7Var6 == null || (e01Var = zz0Var.Q0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 2) {
                                hy7Var = hy7Var3;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var4;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var5;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 1:
                        hy7 hy7Var7 = zz0Var.S0;
                        if (hy7Var7 == null || (e01Var2 = zz0Var.Q0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 2) {
                                hy7Var = hy7Var3;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var4;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var5;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 2:
                        zz0.w(zz0Var);
                        return;
                    default:
                        e01 e01Var3 = zz0Var.Q0;
                        if (e01Var3 != null) {
                            ((lv1) e01Var3).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar3.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        dgcVar3.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f2));
        this.O0 = dgcVar3;
        addView(dgcVar3);
        dgc dgcVar4 = new dgc(context, null);
        dgcVar4.setId(uob.call_more);
        dgcVar4.y(phc.s0, -855638017);
        dgcVar4.setAccessibility(Integer.valueOf(ftb.call_more_accessibility));
        final int i3 = 2;
        dgcVar4.setListener(new agc(this) { // from class: yz0
            public final /* synthetic */ zz0 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                hy7 hy7Var = hy7.b;
                hy7 hy7Var2 = hy7.a;
                hy7 hy7Var3 = hy7.c;
                hy7 hy7Var4 = hy7.o;
                hy7 hy7Var5 = hy7.X;
                zz0 zz0Var = this.b;
                switch (i3) {
                    case 0:
                        hy7 hy7Var6 = zz0Var.R0;
                        if (hy7Var6 == null || (e01Var = zz0Var.Q0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 2) {
                                hy7Var = hy7Var3;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var4;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var5;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 1:
                        hy7 hy7Var7 = zz0Var.S0;
                        if (hy7Var7 == null || (e01Var2 = zz0Var.Q0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 2) {
                                hy7Var = hy7Var3;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var4;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var5;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 2:
                        zz0.w(zz0Var);
                        return;
                    default:
                        e01 e01Var3 = zz0Var.Q0;
                        if (e01Var3 != null) {
                            ((lv1) e01Var3).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar4.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)));
        dgcVar4.setButtonPadding(a24.X(dh4.c().getDisplayMetrics().density * f2));
        this.P0 = dgcVar4;
        addView(dgcVar4);
        dgc dgcVar5 = new dgc(context, null);
        dgcVar5.setId(uob.call_cancel);
        dgcVar5.y(phc.K0, -855638017);
        dgcVar5.setAccessibility(Integer.valueOf(ftb.call_cancel_accessibility));
        final int i4 = 3;
        dgcVar5.setListener(new agc(this) { // from class: yz0
            public final /* synthetic */ zz0 b;

            {
                this.b = this;
            }

            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                hy7 hy7Var = hy7.b;
                hy7 hy7Var2 = hy7.a;
                hy7 hy7Var3 = hy7.c;
                hy7 hy7Var4 = hy7.o;
                hy7 hy7Var5 = hy7.X;
                zz0 zz0Var = this.b;
                switch (i4) {
                    case 0:
                        hy7 hy7Var6 = zz0Var.R0;
                        if (hy7Var6 == null || (e01Var = zz0Var.Q0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 2) {
                                hy7Var = hy7Var3;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var4;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var5;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 1:
                        hy7 hy7Var7 = zz0Var.S0;
                        if (hy7Var7 == null || (e01Var2 = zz0Var.Q0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 == 1) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 2) {
                                hy7Var = hy7Var3;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var4;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var5;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 2:
                        zz0.w(zz0Var);
                        return;
                    default:
                        e01 e01Var3 = zz0Var.Q0;
                        if (e01Var3 != null) {
                            ((lv1) e01Var3).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar5.setMode(yfc.c);
        dgcVar5.setImageSize(new zfc(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        dgcVar5.setButtonPadding(a24.X(f2 * dh4.c().getDisplayMetrics().density));
        addView(dgcVar5);
        bf3 bf3VarP = a06.p(this);
        int id = dgcVar.getId();
        bf3VarP.d(id, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id, 7, dgcVar2.getId(), 6);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, dgcVar3.getId(), 3);
        int id2 = dgcVar2.getId();
        bf3VarP.d(id2, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id2, 7, dgcVar3.getId(), 6);
        bf3VarP.d(id2, 6, dgcVar.getId(), 7);
        bf3VarP.d(id2, 3, dgcVar3.getId(), 3);
        int id3 = dgcVar3.getId();
        bf3VarP.d(id3, 4, 0, 4);
        bf3VarP.d(id3, 3, 0, 3);
        bf3VarP.d(id3, 7, dgcVar4.getId(), 6);
        bf3VarP.d(id3, 6, dgcVar2.getId(), 7);
        int id4 = dgcVar4.getId();
        bf3VarP.d(id4, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id4, 7, dgcVar5.getId(), 6);
        bf3VarP.d(id4, 6, dgcVar3.getId(), 7);
        bf3VarP.d(id4, 3, dgcVar3.getId(), 3);
        int id5 = dgcVar5.getId();
        bf3VarP.d(id5, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id5, 7, 0, 7);
        bf3VarP.d(id5, 6, dgcVar4.getId(), 7);
        bf3VarP.d(id5, 3, dgcVar3.getId(), 3);
        int id6 = view.getId();
        bf3VarP.d(id6, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id6, 7, 0, 7);
        bf3VarP.d(id6, 6, 0, 6);
        bf3VarP.d(id6, 3, dgcVar3.getId(), 3);
        bf3VarP.a(this);
    }

    public static void A(dgc dgcVar, int i, mge mgeVar) {
        dgcVar.y(i, -15987442);
        dgcVar.setMode(yfc.o);
        dgcVar.setAccessibility(mgeVar);
    }

    public static void G(dgc dgcVar, int i, int i2, hy7 hy7Var, mge mgeVar, mge mgeVar2) {
        dgcVar.setVisibility(hy7Var != hy7.o ? 0 : 8);
        int iOrdinal = hy7Var.ordinal();
        if (iOrdinal == 0) {
            A(dgcVar, i2, mgeVar2);
            return;
        }
        if (iOrdinal == 1) {
            x(dgcVar, i, mgeVar);
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        dgcVar.y(i2, -3259817);
        dgcVar.setMode(yfc.w0);
        dgcVar.setAccessibility(mgeVar2);
    }

    private final float[] getBgRadius() {
        return (float[]) this.K0.getValue();
    }

    private final f21 getCallContextMenuDelegate() {
        return (f21) this.L0.getValue();
    }

    private final View getContainer() {
        return (View) this.V0.getValue();
    }

    private final int getContextHeight() {
        int measuredHeight = getContainer().getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getContainer().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        return me4.c(6, dh4.c().getDisplayMetrics().density, measuredHeight + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
    }

    public static void w(zz0 zz0Var) {
        e01 e01Var = zz0Var.Q0;
        if (e01Var != null) {
            zz0Var.getContainer();
            k77[] k77VarArr = CallBottomPanelWidget.w0;
            CallBottomPanelWidget callBottomPanelWidget = (CallBottomPanelWidget) ((lv1) e01Var).b;
            if (((aj1) callBottomPanelWidget.c.getValue()).u()) {
                return;
            }
            h01 h01VarL0 = callBottomPanelWidget.l0();
            aj1 aj1Var = callBottomPanelWidget.m0().c;
            u81 u81Var = (u81) aj1Var.G0.a.getValue();
            boolean z = !u81Var.g;
            y11 y11Var = u81Var.f;
            boolean z2 = (y11Var != null ? y11Var.a : null) != null;
            boolean zA = u81Var.i.a();
            boolean zU = aj1Var.u();
            lg7 lg7VarC = hwf.c();
            if (z) {
                lg7VarC.add(new s6());
            }
            if (z2) {
                lg7VarC.add(new v6());
            }
            if (zU) {
                if (zA) {
                    lg7VarC.add(new u6());
                } else {
                    lg7VarC.add(new t6());
                }
            }
            h01VarL0.g(hwf.a(lg7VarC));
        }
    }

    public static void x(dgc dgcVar, int i, mge mgeVar) {
        dgcVar.y(i, -1);
        dgcVar.setMode(yfc.w0);
        dgcVar.setAccessibility(mgeVar);
    }

    public final void B(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        f21 callContextMenuDelegate = getCallContextMenuDelegate();
        Context context = getContext();
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            l31 l31Var = (l31) next;
            arrayList2.add(new hx3(l31Var.getIcon(), i, l31Var.getTitle()));
            i = i2;
        }
        zq3 zq3VarA = callContextMenuDelegate.a(context, arrayList2, new xz(callContextMenuDelegate, this, arrayList, 1));
        int iX = a24.X(16 * dh4.c().getDisplayMetrics().density);
        int contextHeight = getContextHeight();
        dgc dgcVar = this.M0;
        zq3VarA.showAtLocation(dgcVar, 8388691, iX, contextHeight);
        zq3VarA.setOnDismissListener(new xz0(this, 1));
        l31 l31Var2 = this.T0;
        if (l31Var2 != null) {
            if (!(l31Var2 instanceof h31)) {
                A(dgcVar, l31Var2.a(), l31Var2.getContentDescription());
            } else {
                h31 h31Var = (h31) l31Var2;
                x(dgcVar, h31Var.c, h31Var.f);
            }
        }
    }

    public final void C() {
        hge hgeVar = new hge(r1a.I1);
        int i = n1a.V;
        int[] iArr = new int[2];
        dgc dgcVar = this.N0;
        dgcVar.getLocationOnScreen(iArr);
        Point point = new Point(me4.p(8, dh4.c().getDisplayMetrics().density, Integer.valueOf(iArr[0]).intValue() - (dgcVar.getWidth() / 2)), getContextHeight());
        jme jmeVar = this.U0;
        if (jmeVar != null && jmeVar.isShowing()) {
            jme jmeVar2 = this.U0;
            if (jmeVar2 != null) {
                jmeVar2.e(point, 8388691, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
                return;
            }
            return;
        }
        jme jmeVar3 = this.U0;
        if (jmeVar3 != null) {
            jmeVar3.dismiss();
        }
        jme jmeVar4 = new jme(getContext(), dgcVar, new m(27), new m(28), 0, 0, 96);
        jmeVar4.d(hgeVar);
        jmeVar4.c(Integer.valueOf(i));
        jmeVar4.e(point, 8388691, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
        jmeVar4.setOnDismissListener(new xz0(this, 0));
        this.U0 = jmeVar4;
    }

    public final void F(lg7 lg7Var) {
        if (lg7Var.isEmpty()) {
            return;
        }
        f21 callContextMenuDelegate = getCallContextMenuDelegate();
        zq3 zq3VarA = callContextMenuDelegate.a(getContext(), lg7Var, new j9(callContextMenuDelegate, 5, this));
        int contextHeight = getContextHeight();
        dgc dgcVar = this.P0;
        zq3VarA.showAtLocation(dgcVar, 81, 0, contextHeight);
        zq3VarA.setOnDismissListener(new xz0(this, 2));
        A(dgcVar, phc.s0, new hge(ftb.call_more_accessibility));
    }

    public final void setAudioInfo(l31 l31Var) {
        if (hhd.f(this.T0, l31Var)) {
            return;
        }
        this.T0 = l31Var;
        int iA = l31Var.a();
        mge contentDescription = l31Var.getContentDescription();
        G(this.M0, iA, iA, l31Var instanceof h31 ? hy7.b : hy7.a, contentDescription, contentDescription);
    }

    public final void setClickListener(e01 e01Var) {
        this.Q0 = e01Var;
    }

    public final void setMicrophoneEnabled(hy7 hy7Var) {
        if (this.R0 == hy7Var) {
            return;
        }
        this.R0 = hy7Var;
        G(this.N0, phc.F0, phc.E0, hy7Var, new hge(ftb.call_microphone_enabled_accessibility), new hge(ftb.call_microphone_disabled_accessibility));
    }

    public final void setVideoEnabled(hy7 hy7Var) {
        if (this.S0 == hy7Var) {
            return;
        }
        this.S0 = hy7Var;
        G(this.O0, phc.S0, phc.R0, hy7Var, new hge(ftb.call_video_enabled_accessibility), new hge(ftb.call_video_disabled_accessibility));
    }

    public final void y() {
        f21 callContextMenuDelegate = getCallContextMenuDelegate();
        zq3 zq3Var = callContextMenuDelegate.a;
        if (zq3Var != null) {
            zq3Var.dismiss();
        }
        callContextMenuDelegate.a = null;
        jme jmeVar = this.U0;
        if (jmeVar != null) {
            jmeVar.dismiss();
        }
    }
}
