package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.NoWhenBranchMatchedException;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;

/* loaded from: classes.dex */
public final class f01 extends ConstraintLayout {
    public static final /* synthetic */ int Y0 = 0;
    public final t97 K0;
    public final t97 L0;
    public final t97 M0;
    public final dgc N0;
    public final dgc O0;
    public final dgc P0;
    public final dgc Q0;
    public e01 R0;
    public hy7 S0;
    public hy7 T0;
    public hy7 U0;
    public jme V0;
    public jme W0;
    public l31 X0;

    public f01(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K0 = ez3.O(3, new m(29));
        int iX = a24.X(48 * dh4.c().getDisplayMetrics().density);
        this.L0 = ez3.O(3, new c01(this, 0));
        this.M0 = ez3.O(3, new b5(context, 6));
        dgc dgcVar = new dgc(context, null);
        dgcVar.setId(uob.call_dinamic);
        dgcVar.setLayoutParams(new re3(iX, iX));
        final int i = 0;
        dgcVar.setListener(new agc(this) { // from class: d01
            public final /* synthetic */ f01 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0 */
            /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r8v2 */
            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                e01 e01Var3;
                hy7 hy7Var = hy7.a;
                hy7 hy7Var2 = hy7.c;
                hy7 hy7Var3 = hy7.o;
                hy7 hy7Var4 = hy7.X;
                hy7 hy7Var5 = hy7.b;
                f01 f01Var = this.b;
                switch (i) {
                    case 0:
                        f01.w(f01Var);
                        return;
                    case 1:
                        hy7 hy7Var6 = f01Var.S0;
                        if (hy7Var6 == null || (e01Var = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 2:
                        hy7 hy7Var7 = f01Var.U0;
                        if (hy7Var7 == null || (e01Var2 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 3:
                        hy7 hy7Var8 = f01Var.T0;
                        if (hy7Var8 == null || (e01Var3 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal3 = hy7Var8.ordinal();
                        if (iOrdinal3 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal3 != 1) {
                            if (iOrdinal3 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal3 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal3 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr3 = CallBottomPanelWidget.w0;
                        u01 u01VarM0 = ((CallBottomPanelWidget) ((lv1) e01Var3).b).m0();
                        u01VarM0.getClass();
                        ?? r8 = hy7Var != hy7Var5 ? 0 : 1;
                        iq1 iq1Var = (iq1) u01VarM0.Y.getValue();
                        iq1Var.getClass();
                        iq1.c(iq1Var, "HAND_RAISED", null, null, Integer.valueOf((int) r8), null, null, false, 118);
                        py0 py0Var = (py0) u01VarM0.r().l;
                        ParticipantStatesManager participantStatesManagerF = py0Var.f();
                        if (participantStatesManagerF != 0) {
                            participantStatesManagerF.setOwnHandRaised(r8);
                        }
                        py0Var.x0.set(r8);
                        return;
                    default:
                        e01 e01Var4 = f01Var.R0;
                        if (e01Var4 != null) {
                            ((lv1) e01Var4).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar.setImageSize(new zfc(iX, iX));
        dgcVar.setButtonPadding(a24.W(dh4.c().getDisplayMetrics().density * 3.5d));
        this.N0 = dgcVar;
        dgc dgcVar2 = new dgc(context, null);
        dgcVar2.setId(uob.call_microphone);
        dgcVar2.setLayoutParams(new re3(-2, -2));
        final int i2 = 1;
        dgcVar2.setListener(new agc(this) { // from class: d01
            public final /* synthetic */ f01 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0 */
            /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r8v2 */
            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                e01 e01Var3;
                hy7 hy7Var = hy7.a;
                hy7 hy7Var2 = hy7.c;
                hy7 hy7Var3 = hy7.o;
                hy7 hy7Var4 = hy7.X;
                hy7 hy7Var5 = hy7.b;
                f01 f01Var = this.b;
                switch (i2) {
                    case 0:
                        f01.w(f01Var);
                        return;
                    case 1:
                        hy7 hy7Var6 = f01Var.S0;
                        if (hy7Var6 == null || (e01Var = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 2:
                        hy7 hy7Var7 = f01Var.U0;
                        if (hy7Var7 == null || (e01Var2 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 3:
                        hy7 hy7Var8 = f01Var.T0;
                        if (hy7Var8 == null || (e01Var3 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal3 = hy7Var8.ordinal();
                        if (iOrdinal3 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal3 != 1) {
                            if (iOrdinal3 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal3 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal3 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr3 = CallBottomPanelWidget.w0;
                        u01 u01VarM0 = ((CallBottomPanelWidget) ((lv1) e01Var3).b).m0();
                        u01VarM0.getClass();
                        ?? r8 = hy7Var != hy7Var5 ? 0 : 1;
                        iq1 iq1Var = (iq1) u01VarM0.Y.getValue();
                        iq1Var.getClass();
                        iq1.c(iq1Var, "HAND_RAISED", null, null, Integer.valueOf((int) r8), null, null, false, 118);
                        py0 py0Var = (py0) u01VarM0.r().l;
                        ParticipantStatesManager participantStatesManagerF = py0Var.f();
                        if (participantStatesManagerF != 0) {
                            participantStatesManagerF.setOwnHandRaised(r8);
                        }
                        py0Var.x0.set(r8);
                        return;
                    default:
                        e01 e01Var4 = f01Var.R0;
                        if (e01Var4 != null) {
                            ((lv1) e01Var4).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar2.setImageSize(new zfc(iX, iX));
        dgcVar2.setButtonPadding(a24.W(dh4.c().getDisplayMetrics().density * 3.5d));
        this.O0 = dgcVar2;
        dgc dgcVar3 = new dgc(context, null);
        dgcVar3.setId(uob.call_video);
        dgcVar3.setLayoutParams(new re3(-2, -2));
        dgcVar3.y(phc.R0, -855638017);
        final int i3 = 2;
        dgcVar3.setListener(new agc(this) { // from class: d01
            public final /* synthetic */ f01 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0 */
            /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r8v2 */
            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                e01 e01Var3;
                hy7 hy7Var = hy7.a;
                hy7 hy7Var2 = hy7.c;
                hy7 hy7Var3 = hy7.o;
                hy7 hy7Var4 = hy7.X;
                hy7 hy7Var5 = hy7.b;
                f01 f01Var = this.b;
                switch (i3) {
                    case 0:
                        f01.w(f01Var);
                        return;
                    case 1:
                        hy7 hy7Var6 = f01Var.S0;
                        if (hy7Var6 == null || (e01Var = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 2:
                        hy7 hy7Var7 = f01Var.U0;
                        if (hy7Var7 == null || (e01Var2 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 3:
                        hy7 hy7Var8 = f01Var.T0;
                        if (hy7Var8 == null || (e01Var3 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal3 = hy7Var8.ordinal();
                        if (iOrdinal3 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal3 != 1) {
                            if (iOrdinal3 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal3 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal3 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr3 = CallBottomPanelWidget.w0;
                        u01 u01VarM0 = ((CallBottomPanelWidget) ((lv1) e01Var3).b).m0();
                        u01VarM0.getClass();
                        ?? r8 = hy7Var != hy7Var5 ? 0 : 1;
                        iq1 iq1Var = (iq1) u01VarM0.Y.getValue();
                        iq1Var.getClass();
                        iq1.c(iq1Var, "HAND_RAISED", null, null, Integer.valueOf((int) r8), null, null, false, 118);
                        py0 py0Var = (py0) u01VarM0.r().l;
                        ParticipantStatesManager participantStatesManagerF = py0Var.f();
                        if (participantStatesManagerF != 0) {
                            participantStatesManagerF.setOwnHandRaised(r8);
                        }
                        py0Var.x0.set(r8);
                        return;
                    default:
                        e01 e01Var4 = f01Var.R0;
                        if (e01Var4 != null) {
                            ((lv1) e01Var4).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar3.setImageSize(new zfc(iX, iX));
        dgcVar3.setButtonPadding(a24.W(dh4.c().getDisplayMetrics().density * 3.5d));
        this.P0 = dgcVar3;
        dgc dgcVar4 = new dgc(context, null);
        dgcVar4.setId(o1a.r0);
        dgcVar4.setLayoutParams(new re3(-2, -2));
        dgcVar4.y(n1a.J, -855638017);
        final int i4 = 3;
        dgcVar4.setListener(new agc(this) { // from class: d01
            public final /* synthetic */ f01 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0 */
            /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r8v2 */
            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                e01 e01Var3;
                hy7 hy7Var = hy7.a;
                hy7 hy7Var2 = hy7.c;
                hy7 hy7Var3 = hy7.o;
                hy7 hy7Var4 = hy7.X;
                hy7 hy7Var5 = hy7.b;
                f01 f01Var = this.b;
                switch (i4) {
                    case 0:
                        f01.w(f01Var);
                        return;
                    case 1:
                        hy7 hy7Var6 = f01Var.S0;
                        if (hy7Var6 == null || (e01Var = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 2:
                        hy7 hy7Var7 = f01Var.U0;
                        if (hy7Var7 == null || (e01Var2 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 3:
                        hy7 hy7Var8 = f01Var.T0;
                        if (hy7Var8 == null || (e01Var3 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal3 = hy7Var8.ordinal();
                        if (iOrdinal3 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal3 != 1) {
                            if (iOrdinal3 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal3 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal3 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr3 = CallBottomPanelWidget.w0;
                        u01 u01VarM0 = ((CallBottomPanelWidget) ((lv1) e01Var3).b).m0();
                        u01VarM0.getClass();
                        ?? r8 = hy7Var != hy7Var5 ? 0 : 1;
                        iq1 iq1Var = (iq1) u01VarM0.Y.getValue();
                        iq1Var.getClass();
                        iq1.c(iq1Var, "HAND_RAISED", null, null, Integer.valueOf((int) r8), null, null, false, 118);
                        py0 py0Var = (py0) u01VarM0.r().l;
                        ParticipantStatesManager participantStatesManagerF = py0Var.f();
                        if (participantStatesManagerF != 0) {
                            participantStatesManagerF.setOwnHandRaised(r8);
                        }
                        py0Var.x0.set(r8);
                        return;
                    default:
                        e01 e01Var4 = f01Var.R0;
                        if (e01Var4 != null) {
                            ((lv1) e01Var4).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar4.setImageSize(new zfc(iX, iX));
        dgcVar4.setButtonPadding(a24.W(dh4.c().getDisplayMetrics().density * 3.5d));
        this.Q0 = dgcVar4;
        dgc dgcVar5 = new dgc(context, null);
        dgcVar5.setId(uob.call_cancel);
        dgcVar5.setLayoutParams(new re3(-2, -2));
        dgcVar5.y(n1a.b0, -855638017);
        dgcVar5.setAccessibility(Integer.valueOf(ftb.call_cancel_accessibility));
        final int i5 = 4;
        dgcVar5.setListener(new agc(this) { // from class: d01
            public final /* synthetic */ f01 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0 */
            /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r8v2 */
            @Override // defpackage.agc
            public final void b() {
                e01 e01Var;
                e01 e01Var2;
                e01 e01Var3;
                hy7 hy7Var = hy7.a;
                hy7 hy7Var2 = hy7.c;
                hy7 hy7Var3 = hy7.o;
                hy7 hy7Var4 = hy7.X;
                hy7 hy7Var5 = hy7.b;
                f01 f01Var = this.b;
                switch (i5) {
                    case 0:
                        f01.w(f01Var);
                        return;
                    case 1:
                        hy7 hy7Var6 = f01Var.S0;
                        if (hy7Var6 == null || (e01Var = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal = hy7Var6.ordinal();
                        if (iOrdinal == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().s(hy7Var);
                        return;
                    case 2:
                        hy7 hy7Var7 = f01Var.U0;
                        if (hy7Var7 == null || (e01Var2 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal2 = hy7Var7.ordinal();
                        if (iOrdinal2 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal2 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal2 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                        ((CallBottomPanelWidget) ((lv1) e01Var2).b).m0().u(hy7Var);
                        return;
                    case 3:
                        hy7 hy7Var8 = f01Var.T0;
                        if (hy7Var8 == null || (e01Var3 = f01Var.R0) == null) {
                            return;
                        }
                        int iOrdinal3 = hy7Var8.ordinal();
                        if (iOrdinal3 == 0) {
                            hy7Var = hy7Var5;
                        } else if (iOrdinal3 != 1) {
                            if (iOrdinal3 == 2) {
                                hy7Var = hy7Var2;
                            } else if (iOrdinal3 == 3) {
                                hy7Var = hy7Var3;
                            } else {
                                if (iOrdinal3 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                hy7Var = hy7Var4;
                            }
                        }
                        k77[] k77VarArr3 = CallBottomPanelWidget.w0;
                        u01 u01VarM0 = ((CallBottomPanelWidget) ((lv1) e01Var3).b).m0();
                        u01VarM0.getClass();
                        ?? r8 = hy7Var != hy7Var5 ? 0 : 1;
                        iq1 iq1Var = (iq1) u01VarM0.Y.getValue();
                        iq1Var.getClass();
                        iq1.c(iq1Var, "HAND_RAISED", null, null, Integer.valueOf((int) r8), null, null, false, 118);
                        py0 py0Var = (py0) u01VarM0.r().l;
                        ParticipantStatesManager participantStatesManagerF = py0Var.f();
                        if (participantStatesManagerF != 0) {
                            participantStatesManagerF.setOwnHandRaised(r8);
                        }
                        py0Var.x0.set(r8);
                        return;
                    default:
                        e01 e01Var4 = f01Var.R0;
                        if (e01Var4 != null) {
                            ((lv1) e01Var4).t();
                            return;
                        }
                        return;
                }
            }
        });
        dgcVar5.setMode(yfc.c);
        dgcVar5.setImageSize(new zfc(iX, iX));
        dgcVar5.setButtonPadding(a24.W(dh4.c().getDisplayMetrics().density * 3.5d));
        setLayoutParams(new re3(0, -2));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(getBgRadius(), null, null));
        shapeDrawable.getPaint().setColor(Color.parseColor("#5F2D2D31"));
        setBackground(shapeDrawable);
        int iX2 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        setPadding(iX2, iX2, iX2, iX2);
        addView(dgcVar);
        addView(dgcVar2);
        addView(dgcVar3);
        addView(dgcVar4);
        addView(dgcVar5);
        bf3 bf3VarP = a06.p(this);
        int id = dgcVar.getId();
        bf3VarP.d(id, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id, 7, dgcVar2.getId(), 6);
        float f = 6;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id, 4));
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, dgcVar3.getId(), 3);
        bf3VarP.g(id).d.V = 1;
        int id2 = dgcVar2.getId();
        bf3VarP.d(id2, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id2, 7, dgcVar3.getId(), 6);
        new hw9(bf3VarP, 7, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3VarP.d(id2, 6, dgcVar.getId(), 7);
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3VarP.d(id2, 3, dgcVar3.getId(), 3);
        int id3 = dgcVar3.getId();
        bf3VarP.d(id3, 4, 0, 4);
        bf3VarP.d(id3, 3, 0, 3);
        bf3VarP.d(id3, 7, dgcVar4.getId(), 6);
        new hw9(bf3VarP, 7, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3VarP.d(id3, 6, dgcVar2.getId(), 7);
        new hw9(bf3VarP, 6, id3, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        int id4 = dgcVar4.getId();
        bf3VarP.d(id4, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id4, 7, dgcVar5.getId(), 6);
        new hw9(bf3VarP, 7, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3VarP.d(id4, 6, dgcVar3.getId(), 7);
        new hw9(bf3VarP, 6, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3VarP.d(id4, 3, dgcVar3.getId(), 3);
        int id5 = dgcVar5.getId();
        bf3VarP.d(id5, 4, dgcVar3.getId(), 4);
        bf3VarP.d(id5, 7, 0, 7);
        bf3VarP.d(id5, 6, dgcVar4.getId(), 7);
        new hw9(bf3VarP, 6, id5, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3VarP.d(id5, 3, dgcVar3.getId(), 3);
        bf3VarP.a(this);
    }

    private final float[] getBgRadius() {
        return (float[]) this.K0.getValue();
    }

    private final View getContainer() {
        return (View) this.L0.getValue();
    }

    private final int getContextHeight() {
        int measuredHeight = getContainer().getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getContainer().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        return me4.c(6, dh4.c().getDisplayMetrics().density, measuredHeight + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
    }

    private final w39 getMicrophoneOnDrawable() {
        return (w39) this.M0.getValue();
    }

    public static void w(f01 f01Var) {
        e01 e01Var;
        if (f01Var.X0 == null || (e01Var = f01Var.R0) == null) {
            return;
        }
        ((lv1) e01Var).w(f01Var.getContainer());
    }

    public static void y(dgc dgcVar, Drawable drawable, Drawable drawable2, hy7 hy7Var, mge mgeVar, mge mgeVar2) {
        dgcVar.setVisibility(hy7Var != hy7.o ? 0 : 8);
        int iOrdinal = hy7Var.ordinal();
        if (iOrdinal == 0) {
            dgcVar.A(drawable2, -15987442);
            dgcVar.setMode(yfc.o);
            dgcVar.setAccessibility(mgeVar2);
            return;
        }
        yfc yfcVar = yfc.w0;
        if (iOrdinal == 1) {
            dgcVar.A(drawable, -1);
            dgcVar.setMode(yfcVar);
            dgcVar.setAccessibility(mgeVar);
        } else if (iOrdinal == 2) {
            dgcVar.A(drawable2, -15987442);
            dgcVar.setMode(yfc.Y);
            dgcVar.setAccessibility(mgeVar);
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            dgcVar.A(drawable2, -3259817);
            dgcVar.setMode(yfcVar);
            dgcVar.setAccessibility(mgeVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.M0.a() && this.S0 == hy7.b) {
            getMicrophoneOnDrawable().start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (this.M0.a()) {
            getMicrophoneOnDrawable().stop();
        }
        super.onDetachedFromWindow();
    }

    public final void setAudioInfo(l31 l31Var) {
        if (hhd.f(this.X0, l31Var)) {
            return;
        }
        this.X0 = l31Var;
        int iA = l31Var.a();
        mge contentDescription = l31Var.getContentDescription();
        Drawable drawableB = gq3.b(getContext(), iA);
        y(this.N0, drawableB, drawableB, l31Var instanceof i31 ? hy7.a : hy7.b, contentDescription, contentDescription);
    }

    public final void setClickListener(e01 e01Var) {
        this.R0 = e01Var;
    }

    public final void setMicrophoneEnabled(hy7 hy7Var) {
        if (this.S0 == hy7Var) {
            return;
        }
        this.S0 = hy7Var;
        y(this.O0, getMicrophoneOnDrawable(), gq3.b(getContext(), n1a.X), hy7Var, new hge(ftb.call_microphone_enabled_accessibility), new hge(ftb.call_microphone_disabled_accessibility));
        if (hy7Var == hy7.b) {
            getMicrophoneOnDrawable().start();
        } else {
            getMicrophoneOnDrawable().stop();
        }
    }

    public final void setRaiseHand(hy7 hy7Var) {
        hy7 hy7Var2;
        jme jmeVar;
        hy7 hy7Var3 = this.T0;
        if (hy7Var3 == hy7Var) {
            return;
        }
        if (hy7Var3 != null && hy7Var3 == (hy7Var2 = hy7.b) && hy7Var != hy7Var2 && (jmeVar = this.W0) != null) {
            jmeVar.a();
        }
        this.T0 = hy7Var;
        int i = n1a.J;
        Drawable drawableB = gq3.b(getContext(), i);
        Drawable drawableB2 = gq3.b(getContext(), i);
        hge hgeVar = new hge(ftb.call_raise_hand_enabled_accessibility);
        hge hgeVar2 = new hge(ftb.call_raise_hand_disabled_accessibility);
        int i2 = hy7Var != hy7.o ? 0 : 8;
        dgc dgcVar = this.Q0;
        dgcVar.setVisibility(i2);
        int iOrdinal = hy7Var.ordinal();
        yfc yfcVar = yfc.w0;
        if (iOrdinal == 0) {
            dgcVar.A(drawableB2, -1);
            dgcVar.setMode(yfcVar);
            dgcVar.setAccessibility(hgeVar2);
            return;
        }
        if (iOrdinal == 1) {
            dgcVar.A(drawableB, -1);
            dgcVar.setMode(yfc.Z);
            dgcVar.setAccessibility(hgeVar);
        } else if (iOrdinal == 2) {
            dgcVar.A(drawableB2, -15987442);
            dgcVar.setMode(yfc.Y);
            dgcVar.setAccessibility(hgeVar);
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            dgcVar.A(drawableB2, -3259817);
            dgcVar.setMode(yfcVar);
            dgcVar.setAccessibility(hgeVar2);
        }
    }

    public final void setVideoEnabled(hy7 hy7Var) {
        if (this.U0 == hy7Var) {
            return;
        }
        this.U0 = hy7Var;
        y(this.P0, gq3.b(getContext(), n1a.C0), gq3.b(getContext(), n1a.A0), hy7Var, new hge(ftb.call_video_enabled_accessibility), new hge(ftb.call_video_disabled_accessibility));
    }

    public final void setVolumeMicrophone(float f) {
        w39 microphoneOnDrawable = getMicrophoneOnDrawable();
        microphoneOnDrawable.getClass();
        float fI = gwf.i(f, 0.0f, 1.0f);
        if (microphoneOnDrawable.x0 == fI) {
            return;
        }
        microphoneOnDrawable.x0 = fI;
        bg bgVar = microphoneOnDrawable.Y;
        PropertyValuesHolder[] propertyValuesHolderArr = {PropertyValuesHolder.ofFloat(bgVar, bgVar.a, fI)};
        ObjectAnimator objectAnimator = microphoneOnDrawable.Z;
        objectAnimator.setValues(propertyValuesHolderArr);
        objectAnimator.start();
        microphoneOnDrawable.invalidateSelf();
    }

    public final jme x(jme jmeVar, View view, hge hgeVar, s16 s16Var, Integer num) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Point point = new Point(me4.p(12, dh4.c().getDisplayMetrics().density, Integer.valueOf(iArr[0]).intValue() - (view.getWidth() / 2)), getContextHeight());
        if (jmeVar != null && jmeVar.isShowing()) {
            jmeVar.e(point, 8388691, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
            return jmeVar;
        }
        if (jmeVar != null) {
            jmeVar.dismiss();
        }
        jme jmeVar2 = new jme(getContext(), view, new m(27), new a01(0), 0, 0, 96);
        jmeVar2.d(hgeVar);
        jmeVar2.c(num);
        jmeVar2.e(point, 8388691, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS);
        jmeVar2.setOnDismissListener(new b01(0, s16Var));
        return jmeVar2;
    }
}
