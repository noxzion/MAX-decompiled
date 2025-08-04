package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.a06;
import defpackage.aq;
import defpackage.cic;
import defpackage.ckc;
import defpackage.db4;
import defpackage.fja;
import defpackage.jjd;
import defpackage.k93;
import defpackage.kdf;
import defpackage.o2a;
import defpackage.ov7;
import defpackage.r5;
import defpackage.r7e;
import defpackage.urd;
import defpackage.v2b;
import defpackage.wce;
import defpackage.wia;
import defpackage.xs7;
import defpackage.yqb;
import defpackage.zrb;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lru/ok/messages/views/dialogs/SaveToGalleryDialog;", "Lru/ok/messages/views/dialogs/FrgDlgBase;", "<init>", "()V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class SaveToGalleryDialog extends FrgDlgBase {
    public static final SaveToGalleryDialog o1(String str, boolean z) {
        SaveToGalleryDialog saveToGalleryDialog = new SaveToGalleryDialog();
        saveToGalleryDialog.Y0(jjd.j(new wia("ru.ok.tamtam.extra.EXTRA_URL", str), new wia("ru.ok.tamtam.extra.EXTRA_GIF", Boolean.valueOf(z))));
        return saveToGalleryDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        wce wceVarE;
        if (urd.k(c0())) {
            q1();
        } else {
            urd.I(this, urd.v(), 157);
        }
        LayoutInflater layoutInflaterS0 = this.d1;
        if (layoutInflaterS0 == null) {
            layoutInflaterS0 = S0();
        }
        View viewInflate = layoutInflaterS0.inflate(zrb.dialog_progress_with_text, (ViewGroup) null);
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(yqb.dialog_progress__text);
        appCompatTextView.setText(i0(cic.q2));
        if (appCompatTextView.isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = appCompatTextView.getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        appCompatTextView.setTextColor(wceVarE.F);
        return new ov7(V0()).f(viewInflate).a();
    }

    @Override // ru.ok.messages.views.dialogs.FrgDlgBase
    public final void n1(int i, String[] strArr, int[] iArr) {
        if (i != 157) {
            return;
        }
        r5 r5Var = (c0() == null || c0().isFinishing()) ? null : (r5) c0();
        if (r5Var == null || !urd.R(r5Var, null, strArr, iArr, urd.v(), cic.e2, cic.d2)) {
            f1();
        } else {
            q1();
        }
    }

    public final void p1(boolean z) {
        k93 k93Var;
        aq aqVar;
        v2b v2bVar = this.I1;
        if (v2bVar != null && (k93Var = (k93) v2bVar.b) != null && (aqVar = (aq) ((o2a) k93Var).getAccessor().c(aq.class)) != null && ((kdf) aqVar).c()) {
            a06.H(0, V0(), i0(z ? cic.s2 : cic.r2));
        }
        f1();
    }

    public final void q1() {
        String string = U0().getString("ru.ok.tamtam.extra.EXTRA_URL");
        if (string == null) {
            p1(false);
        } else {
            xs7.E(xs7.A(this), null, null, new ckc(this, string, U0().getBoolean("ru.ok.tamtam.extra.EXTRA_GIF"), null), 3);
        }
    }
}
