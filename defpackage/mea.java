package defpackage;

import android.content.Context;
import android.view.View;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class mea extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ nea o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mea(nea neaVar, int i, boolean z) {
        super(9, (Object) null);
        this.c = i;
        this.o = neaVar;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        OneMeButton oneMeButton;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        switch (this.c) {
            case 0:
                pda pdaVarR = (pda) obj2;
                if (hhd.f((pda) obj, pdaVarR)) {
                    return;
                }
                nea neaVar = this.o;
                if (pdaVarR == null) {
                    pdaVarR = km4.y0.r(neaVar);
                }
                neaVar.onThemeChanged(pdaVarR);
                return;
            case 1:
                if (((fea) obj) != ((fea) obj2)) {
                    nea neaVar2 = this.o;
                    neaVar2.l();
                    neaVar2.k();
                    if (neaVar2.g()) {
                        return;
                    }
                    neaVar2.requestLayout();
                    return;
                }
                return;
            case 2:
                dea deaVar = (dea) obj2;
                if (hhd.f((dea) obj, deaVar)) {
                    return;
                }
                nea neaVar3 = this.o;
                nea.d(neaVar3, deaVar);
                neaVar3.k();
                if (neaVar3.g()) {
                    return;
                }
                neaVar3.requestLayout();
                return;
            case 3:
                final bea beaVar = (bea) obj2;
                bea beaVar2 = (bea) obj;
                nea neaVar4 = this.o;
                if ((neaVar4.getForm() == fea.a || neaVar4.getForm() == fea.c) && !hhd.f(beaVar2, beaVar)) {
                    neaVar4.removeView(neaVar4.E0);
                    Context context = neaVar4.getContext();
                    pda customTheme = neaVar4.getCustomTheme();
                    OneMeButton oneMeButton2 = null;
                    if (beaVar instanceof vda) {
                        oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setCustomTheme(customTheme);
                        oneMeButton.d(Integer.valueOf(phc.d0), true);
                        final int i = 0;
                        a24.Z(oneMeButton, 300L, new View.OnClickListener() { // from class: zle
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i) {
                                    case 0:
                                        ((vda) beaVar).a.invoke(view);
                                        break;
                                    case 1:
                                        ((wda) beaVar).a.invoke(view);
                                        break;
                                    default:
                                        ((gea) ((zda) beaVar).a).b.invoke(view);
                                        break;
                                }
                            }
                        });
                    } else if (beaVar instanceof wda) {
                        oneMeButton = new OneMeButton(context, null);
                        oneMeButton.setCustomTheme(customTheme);
                        oneMeButton.d(Integer.valueOf(phc.p0), true);
                        final int i2 = 1;
                        a24.Z(oneMeButton, 300L, new View.OnClickListener() { // from class: zle
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i2) {
                                    case 0:
                                        ((vda) beaVar).a.invoke(view);
                                        break;
                                    case 1:
                                        ((wda) beaVar).a.invoke(view);
                                        break;
                                    default:
                                        ((gea) ((zda) beaVar).a).b.invoke(view);
                                        break;
                                }
                            }
                        });
                    } else if (beaVar instanceof zda) {
                        jea jeaVar = ((zda) beaVar).a;
                        if (!(jeaVar instanceof gea)) {
                            if (!(jeaVar instanceof iea) && !(jeaVar instanceof hea)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw new el9("Left action should not support search icon");
                        }
                        OneMeButton oneMeButton3 = new OneMeButton(context, null);
                        oneMeButton3.setCustomTheme(customTheme);
                        oneMeButton3.d(Integer.valueOf(((gea) jeaVar).a), true);
                        final int i3 = 2;
                        a24.Z(oneMeButton3, 300L, new View.OnClickListener() { // from class: zle
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i3) {
                                    case 0:
                                        ((vda) beaVar).a.invoke(view);
                                        break;
                                    case 1:
                                        ((wda) beaVar).a.invoke(view);
                                        break;
                                    default:
                                        ((gea) ((zda) beaVar).a).b.invoke(view);
                                        break;
                                }
                            }
                        });
                        oneMeButton = oneMeButton3;
                    } else {
                        if (!(beaVar instanceof yda)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        oneMeButton = null;
                    }
                    if (oneMeButton != null) {
                        oneMeButton.setId(qhc.N);
                        oneMeButton2 = oneMeButton;
                    }
                    neaVar4.E0 = oneMeButton2;
                    if (oneMeButton2 != null) {
                        neaVar4.addView(oneMeButton2);
                        x87.H(oneMeButton2, a24.X(40 * dh4.c().getDisplayMetrics().density), a24.X(52 * dh4.c().getDisplayMetrics().density));
                    }
                    neaVar4.k();
                    if (neaVar4.g()) {
                        return;
                    }
                    neaVar4.requestLayout();
                    return;
                }
                return;
            case 4:
                wia wiaVar = (wia) obj2;
                nea neaVar5 = this.o;
                int iOrdinal = neaVar5.getForm().ordinal();
                if (iOrdinal == 0) {
                    iIntValue = wiaVar != null ? ((Number) wiaVar.a).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density);
                    iIntValue2 = wiaVar != null ? ((Number) wiaVar.b).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density);
                } else {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        iIntValue3 = wiaVar != null ? ((Number) wiaVar.a).intValue() : a24.X(4 * dh4.c().getDisplayMetrics().density);
                        iIntValue4 = wiaVar != null ? ((Number) wiaVar.b).intValue() : a24.X(4 * dh4.c().getDisplayMetrics().density);
                        neaVar5.setPadding(iIntValue3, 0, iIntValue4, 0);
                        return;
                    }
                    iIntValue = wiaVar != null ? ((Number) wiaVar.a).intValue() : a24.X(16 * dh4.c().getDisplayMetrics().density);
                    iIntValue2 = wiaVar != null ? ((Number) wiaVar.b).intValue() : a24.X(12 * dh4.c().getDisplayMetrics().density);
                }
                iIntValue3 = iIntValue;
                iIntValue4 = iIntValue2;
                neaVar5.setPadding(iIntValue3, 0, iIntValue4, 0);
                return;
            default:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                nea neaVar6 = this.o;
                if (zBooleanValue2 != zBooleanValue) {
                    neaVar6.k();
                }
                if (neaVar6.z0.a()) {
                    ((ddd) neaVar6.z0.getValue()).a(zBooleanValue);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mea(nea neaVar, int i) {
        this.c = i;
        switch (i) {
            case 2:
                yda ydaVar = yda.a;
                this.o = neaVar;
                super(9, ydaVar);
                break;
            case 3:
                yda ydaVar2 = yda.a;
                this.o = neaVar;
                super(9, ydaVar2);
                break;
            case 4:
            default:
                fea feaVar = fea.a;
                this.o = neaVar;
                super(9, feaVar);
                break;
            case 5:
                Boolean bool = Boolean.FALSE;
                this.o = neaVar;
                super(9, bool);
                break;
        }
    }
}
