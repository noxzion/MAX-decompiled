package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import java.util.EnumMap;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class zoc extends LinearLayout {
    public static final AccelerateDecelerateInterpolator B0 = new AccelerateDecelerateInterpolator();
    public final EnumMap A0;
    public s16 a;
    public final t97 b;
    public s16 c;
    public final t97 o;
    public s16 w0;
    public final t97 x0;
    public final EnumMap y0;
    public final EnumMap z0;

    public zoc(final Context context) {
        super(context);
        this.a = new vfc(5);
        final int i = 0;
        this.b = ez3.O(3, new s16() { // from class: soc
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        qoc qocVar = new qoc(context);
                        qocVar.setImageDrawable(gq3.b(qocVar.getContext(), l9a.u));
                        final zoc zocVar = this;
                        final int i2 = 0;
                        a24.Z(qocVar, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i2) {
                                    case 0:
                                        zocVar.a.invoke();
                                        break;
                                    case 1:
                                        zocVar.c.invoke();
                                        break;
                                    default:
                                        zocVar.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams = qocVar.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, a24.X(4 * dh4.c().getDisplayMetrics().density));
                        qocVar.setLayoutParams(marginLayoutParams);
                        return qocVar;
                    case 1:
                        qoc qocVar2 = new qoc(context);
                        qocVar2.setImageDrawable(gq3.b(qocVar2.getContext(), l9a.q));
                        final zoc zocVar2 = this;
                        final int i3 = 1;
                        a24.Z(qocVar2, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i3) {
                                    case 0:
                                        zocVar2.a.invoke();
                                        break;
                                    case 1:
                                        zocVar2.c.invoke();
                                        break;
                                    default:
                                        zocVar2.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams2 = qocVar2.getLayoutParams();
                        if (layoutParams2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, a24.X(8 * dh4.c().getDisplayMetrics().density));
                        qocVar2.setLayoutParams(marginLayoutParams2);
                        return qocVar2;
                    default:
                        qoc qocVar3 = new qoc(context);
                        qocVar3.setImageDrawable(gq3.b(qocVar3.getContext(), l9a.p));
                        final zoc zocVar3 = this;
                        final int i4 = 2;
                        a24.Z(qocVar3, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i4) {
                                    case 0:
                                        zocVar3.a.invoke();
                                        break;
                                    case 1:
                                        zocVar3.c.invoke();
                                        break;
                                    default:
                                        zocVar3.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams3 = qocVar3.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, a24.X(8 * dh4.c().getDisplayMetrics().density));
                        qocVar3.setLayoutParams(marginLayoutParams3);
                        return qocVar3;
                }
            }
        });
        this.c = new vfc(5);
        final int i2 = 1;
        this.o = ez3.O(3, new s16() { // from class: soc
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        qoc qocVar = new qoc(context);
                        qocVar.setImageDrawable(gq3.b(qocVar.getContext(), l9a.u));
                        final zoc zocVar = this;
                        final int i22 = 0;
                        a24.Z(qocVar, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i22) {
                                    case 0:
                                        zocVar.a.invoke();
                                        break;
                                    case 1:
                                        zocVar.c.invoke();
                                        break;
                                    default:
                                        zocVar.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams = qocVar.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, a24.X(4 * dh4.c().getDisplayMetrics().density));
                        qocVar.setLayoutParams(marginLayoutParams);
                        return qocVar;
                    case 1:
                        qoc qocVar2 = new qoc(context);
                        qocVar2.setImageDrawable(gq3.b(qocVar2.getContext(), l9a.q));
                        final zoc zocVar2 = this;
                        final int i3 = 1;
                        a24.Z(qocVar2, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i3) {
                                    case 0:
                                        zocVar2.a.invoke();
                                        break;
                                    case 1:
                                        zocVar2.c.invoke();
                                        break;
                                    default:
                                        zocVar2.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams2 = qocVar2.getLayoutParams();
                        if (layoutParams2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, a24.X(8 * dh4.c().getDisplayMetrics().density));
                        qocVar2.setLayoutParams(marginLayoutParams2);
                        return qocVar2;
                    default:
                        qoc qocVar3 = new qoc(context);
                        qocVar3.setImageDrawable(gq3.b(qocVar3.getContext(), l9a.p));
                        final zoc zocVar3 = this;
                        final int i4 = 2;
                        a24.Z(qocVar3, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i4) {
                                    case 0:
                                        zocVar3.a.invoke();
                                        break;
                                    case 1:
                                        zocVar3.c.invoke();
                                        break;
                                    default:
                                        zocVar3.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams3 = qocVar3.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, a24.X(8 * dh4.c().getDisplayMetrics().density));
                        qocVar3.setLayoutParams(marginLayoutParams3);
                        return qocVar3;
                }
            }
        });
        this.w0 = new vfc(5);
        final int i3 = 2;
        this.x0 = ez3.O(3, new s16() { // from class: soc
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        qoc qocVar = new qoc(context);
                        qocVar.setImageDrawable(gq3.b(qocVar.getContext(), l9a.u));
                        final zoc zocVar = this;
                        final int i22 = 0;
                        a24.Z(qocVar, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i22) {
                                    case 0:
                                        zocVar.a.invoke();
                                        break;
                                    case 1:
                                        zocVar.c.invoke();
                                        break;
                                    default:
                                        zocVar.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams = qocVar.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, a24.X(4 * dh4.c().getDisplayMetrics().density));
                        qocVar.setLayoutParams(marginLayoutParams);
                        return qocVar;
                    case 1:
                        qoc qocVar2 = new qoc(context);
                        qocVar2.setImageDrawable(gq3.b(qocVar2.getContext(), l9a.q));
                        final zoc zocVar2 = this;
                        final int i32 = 1;
                        a24.Z(qocVar2, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i32) {
                                    case 0:
                                        zocVar2.a.invoke();
                                        break;
                                    case 1:
                                        zocVar2.c.invoke();
                                        break;
                                    default:
                                        zocVar2.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams2 = qocVar2.getLayoutParams();
                        if (layoutParams2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, a24.X(8 * dh4.c().getDisplayMetrics().density));
                        qocVar2.setLayoutParams(marginLayoutParams2);
                        return qocVar2;
                    default:
                        qoc qocVar3 = new qoc(context);
                        qocVar3.setImageDrawable(gq3.b(qocVar3.getContext(), l9a.p));
                        final zoc zocVar3 = this;
                        final int i4 = 2;
                        a24.Z(qocVar3, 300L, new View.OnClickListener() { // from class: roc
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i4) {
                                    case 0:
                                        zocVar3.a.invoke();
                                        break;
                                    case 1:
                                        zocVar3.c.invoke();
                                        break;
                                    default:
                                        zocVar3.w0.invoke();
                                        break;
                                }
                            }
                        });
                        ViewGroup.LayoutParams layoutParams3 = qocVar3.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams3.setMargins(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, a24.X(8 * dh4.c().getDisplayMetrics().density));
                        qocVar3.setLayoutParams(marginLayoutParams3);
                        return qocVar3;
                }
            }
        });
        this.y0 = new EnumMap(toc.class);
        this.z0 = new EnumMap(toc.class);
        this.A0 = new EnumMap(toc.class);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setOrientation(1);
    }

    public static void a(toc tocVar, EnumMap enumMap, EnumMap enumMap2, u16 u16Var) {
        ValueAnimator valueAnimator = (ValueAnimator) enumMap.get(tocVar);
        if (valueAnimator != null) {
            vx3.f(valueAnimator);
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) enumMap2.get(tocVar);
        if (valueAnimator2 != null) {
            vx3.f(valueAnimator2);
        }
        enumMap2.put((EnumMap) tocVar, (toc) null);
        enumMap.put((EnumMap) tocVar, (toc) u16Var.invoke(valueAnimator));
    }

    private final qoc getMentionButton() {
        return (qoc) this.o.getValue();
    }

    private final qoc getReactionButton() {
        return (qoc) this.x0.getValue();
    }

    private final qoc getScrollToBottomButton() {
        return (qoc) this.b.getValue();
    }

    public final void b(toc tocVar) {
        qoc qocVarD = d(tocVar);
        EnumMap enumMap = this.z0;
        if (enumMap.get(tocVar) != null) {
            return;
        }
        ViewParent parent = qocVarD.getParent();
        EnumMap enumMap2 = this.y0;
        if (parent == null && enumMap2.get(tocVar) == null) {
            return;
        }
        EnumMap enumMap3 = this.A0;
        s16 s16Var = (s16) enumMap3.remove(tocVar);
        if (s16Var != null) {
            s16Var.invoke();
        }
        ValueAnimator valueAnimator = (ValueAnimator) enumMap.get(tocVar);
        if (valueAnimator != null) {
            vx3.f(valueAnimator);
        }
        enumMap.put((EnumMap) tocVar, (toc) null);
        ValueAnimator valueAnimator2 = (ValueAnimator) enumMap2.get(tocVar);
        if (valueAnimator2 != null) {
            vx3.f(valueAnimator2);
        }
        enumMap2.put((EnumMap) tocVar, (toc) null);
        if (isInLayout()) {
            enumMap.put((EnumMap) tocVar, (toc) new ValueAnimator());
            enumMap3.put((EnumMap) tocVar, (toc) mcf.b(this, new voc(this, tocVar)));
        } else {
            qoc qocVarD2 = d(tocVar);
            a(tocVar, enumMap, enumMap2, new yoc(qocVarD2, this, tocVar, this, qocVarD2));
        }
    }

    public final void c(toc tocVar) {
        qoc qocVarD = d(tocVar);
        EnumMap enumMap = this.y0;
        if (enumMap.get(tocVar) != null) {
            return;
        }
        ViewParent parent = qocVarD.getParent();
        EnumMap enumMap2 = this.z0;
        if (parent == null || enumMap2.get(tocVar) != null) {
            EnumMap enumMap3 = this.A0;
            s16 s16Var = (s16) enumMap3.remove(tocVar);
            if (s16Var != null) {
                s16Var.invoke();
            }
            ValueAnimator valueAnimator = (ValueAnimator) enumMap2.get(tocVar);
            if (valueAnimator != null) {
                vx3.f(valueAnimator);
            }
            enumMap2.put((EnumMap) tocVar, (toc) null);
            ValueAnimator valueAnimator2 = (ValueAnimator) enumMap.get(tocVar);
            if (valueAnimator2 != null) {
                vx3.f(valueAnimator2);
            }
            enumMap.put((EnumMap) tocVar, (toc) null);
            if (isInLayout()) {
                enumMap.put((EnumMap) tocVar, (toc) new ValueAnimator());
                enumMap3.put((EnumMap) tocVar, (toc) mcf.b(this, new kq2(qocVarD, this, tocVar)));
                return;
            }
            if (qocVarD.getParent() != null) {
                removeView(qocVarD);
            }
            if (tocVar == toc.a) {
                addView(qocVarD, getChildCount());
            } else {
                addView(qocVarD, 0);
            }
            a(tocVar, enumMap, enumMap2, new to1(qocVarD, this, tocVar, 13));
        }
    }

    public final qoc d(toc tocVar) {
        int i = uoc.$EnumSwitchMapping$0[tocVar.ordinal()];
        if (i == 1) {
            return getScrollToBottomButton();
        }
        if (i == 2) {
            return getMentionButton();
        }
        if (i == 3) {
            return getReactionButton();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void setOnClickListener(u16 u16Var) {
        this.a = new r8b(1, u16Var);
        this.c = new r8b(2, u16Var);
        this.w0 = new r8b(3, u16Var);
    }
}
