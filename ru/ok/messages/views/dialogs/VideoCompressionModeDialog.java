package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import defpackage.cic;
import defpackage.n06;
import defpackage.n2f;
import defpackage.ov7;
import defpackage.pc;
import defpackage.pz4;
import defpackage.x06;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lru/ok/messages/views/dialogs/VideoCompressionModeDialog;", "Lru/ok/messages/views/dialogs/FrgDlgBase;", "<init>", "()V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class VideoCompressionModeDialog extends FrgDlgBase {
    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        pz4 pz4Var = n2f.Y;
        pz4Var.getClass();
        n2f[] n2fVarArr = (n2f[]) n06.E(pz4Var, new n2f[0]);
        ArrayList arrayList = new ArrayList(n2fVarArr.length);
        for (n2f n2fVar : n2fVarArr) {
            arrayList.add(n2fVar.a.a);
        }
        ov7 ov7VarE = new ov7(V0()).e(i0(cic.j1));
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new String[0]);
        x06 x06Var = new x06(this, n2fVarArr, 4);
        pc pcVar = ov7VarE.a;
        pcVar.p = charSequenceArr;
        pcVar.r = x06Var;
        return ov7VarE.a();
    }
}
