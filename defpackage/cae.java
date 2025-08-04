package defpackage;

import android.content.Context;
import android.widget.Button;
import androidx.appcompat.widget.TamAlertDialogLayout;

/* loaded from: classes.dex */
public final class cae extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ TamAlertDialogLayout o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cae(TamAlertDialogLayout tamAlertDialogLayout, int i) {
        super(9, (Object) null);
        this.c = i;
        this.o = tamAlertDialogLayout;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        Button buttonNeutral;
        wce wceVarE;
        Button buttonNegative;
        wce wceVarE2;
        TamAlertDialogLayout tamAlertDialogLayout = this.o;
        switch (this.c) {
            case 0:
                if (((vce) obj) != ((vce) obj2) && (buttonNeutral = tamAlertDialogLayout.getButtonNeutral()) != null) {
                    if (tamAlertDialogLayout.isInEditMode()) {
                        wceVarE = db4.e0;
                    } else {
                        Context context = tamAlertDialogLayout.getContext();
                        r7e r7eVar = wce.a0;
                        wceVarE = fja.E(context);
                    }
                    tamAlertDialogLayout.g(buttonNeutral, wceVarE);
                    break;
                }
                break;
            default:
                if (((vce) obj) != ((vce) obj2) && (buttonNegative = tamAlertDialogLayout.getButtonNegative()) != null) {
                    if (tamAlertDialogLayout.isInEditMode()) {
                        wceVarE2 = db4.e0;
                    } else {
                        Context context2 = tamAlertDialogLayout.getContext();
                        r7e r7eVar2 = wce.a0;
                        wceVarE2 = fja.E(context2);
                    }
                    tamAlertDialogLayout.f(buttonNegative, wceVarE2);
                    break;
                }
                break;
        }
    }
}
