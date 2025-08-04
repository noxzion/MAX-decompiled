package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import defpackage.cic;
import defpackage.dhe;
import defpackage.fja;
import defpackage.g00;
import defpackage.jjd;
import defpackage.ov7;
import defpackage.pc;
import defpackage.q23;
import defpackage.qjb;
import defpackage.r7e;
import defpackage.rf0;
import defpackage.rjb;
import defpackage.t23;
import defpackage.udd;
import defpackage.ujb;
import defpackage.w7f;
import defpackage.wce;
import defpackage.wia;
import defpackage.x06;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lru/ok/messages/views/dialogs/VideoQualityPickerDialog;", "Lru/ok/messages/views/dialogs/FrgDlgBase;", "<init>", "()V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class VideoQualityPickerDialog extends FrgDlgBase {
    public static final VideoQualityPickerDialog o1(ArrayList arrayList, qjb qjbVar, boolean z) {
        VideoQualityPickerDialog videoQualityPickerDialog = new VideoQualityPickerDialog();
        t23.J(arrayList, rjb.g);
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new ujb((rjb) it.next()));
        }
        videoQualityPickerDialog.Y0(jjd.j(new wia("ru.ok.tamtam.extra.QUALITIES", arrayList2), new wia("ru.ok.tamtam.extra.CURRENT_QUALITY", qjbVar), new wia("ru.ok.tamtam.extra.SHOW_SIZE", Boolean.valueOf(z))));
        return videoQualityPickerDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        int i;
        boolean z = true;
        ArrayList parcelableArrayList = U0().getParcelableArrayList("ru.ok.tamtam.extra.QUALITIES");
        boolean z2 = U0().getBoolean("ru.ok.tamtam.extra.SHOW_SIZE");
        qjb qjbVar = (qjb) U0().getSerializable("ru.ok.tamtam.extra.CURRENT_QUALITY");
        if (qjbVar != null) {
            Iterator it = parcelableArrayList.iterator();
            i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((ujb) it.next()).a.a == qjbVar) {
                    break;
                }
                i++;
            }
        } else {
            i = 0;
        }
        Context contextV0 = V0();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(contextV0);
        ArrayList arrayList = new ArrayList(q23.H(parcelableArrayList, 10));
        Iterator it2 = parcelableArrayList.iterator();
        while (it2.hasNext()) {
            rjb rjbVar = ((ujb) it2.next()).a;
            boolean z3 = rjbVar.f;
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) rjbVar.a.a);
            if (z2) {
                String strW = dhe.w(rjbVar.e, z, null);
                spannableStringBuilderAppend.append(' ').append(z3 ? rf0.h("– ", strW) : rf0.h("~ ", strW), new ForegroundColorSpan(wceVarE.M), 34);
            }
            if (z3) {
                spannableStringBuilderAppend.append(' ').append(rf0.h("– ", i0(cic.M1)), new ForegroundColorSpan(wceVarE.M), 17);
            }
            arrayList.add(spannableStringBuilderAppend);
            z = true;
        }
        ov7 ov7VarE = new ov7(V0()).e(i0(cic.r3));
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new SpannableStringBuilder[0]);
        x06 x06Var = new x06(this, parcelableArrayList, 5);
        pc pcVar = ov7VarE.a;
        pcVar.p = charSequenceArr;
        pcVar.r = x06Var;
        pcVar.u = i;
        pcVar.t = true;
        String strI0 = i0(cic.r);
        g00 g00Var = new g00(4, this);
        pc pcVar2 = ov7VarE.a;
        pcVar2.k = strI0;
        pcVar2.l = g00Var;
        return ov7VarE.a();
    }

    public final void p1(w7f w7fVar) {
        udd.q("ru.ok.messages.views.dialogs.VideoQualityPickerDialog", "set fragment result " + w7fVar);
        g0().e0("VideoQualityPickerDialog:result:request", jjd.j(new wia("VideoQualityPickerDialog:result:key", w7fVar)));
        g1(false, false);
    }
}
