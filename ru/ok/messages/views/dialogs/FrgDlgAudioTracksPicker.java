package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import android.content.res.Resources;
import defpackage.cic;
import defpackage.dhe;
import defpackage.g00;
import defpackage.h00;
import defpackage.o2a;
import defpackage.ooe;
import defpackage.ov7;
import defpackage.pc;
import defpackage.r1g;
import defpackage.vl;
import java.util.ArrayList;
import java.util.Locale;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;

/* loaded from: classes2.dex */
public class FrgDlgAudioTracksPicker extends FrgDlgChecked<FrgAttachVideo> {
    public ArrayList J1;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() throws Resources.NotFoundException {
        ov7 ov7Var = new ov7(V0());
        ov7Var.e(i0(cic.g));
        this.J1 = U0().getParcelableArrayList("ru.ok.tamtam.extra.AUDIO_TRACKS");
        ooe ooeVar = (ooe) U0().getParcelable("ru.ok.tamtam.extra.CURRENT_AUDIO_TRACK");
        Locale localeU = ((o2a) vl.b()).n().a.u();
        ArrayList arrayList = new ArrayList();
        int i = -1;
        for (int i2 = 0; i2 < this.J1.size(); i2++) {
            ooe ooeVar2 = (ooe) this.J1.get(i2);
            String string = ooeVar2.b;
            String str = ooeVar2.c;
            String strE = null;
            if (!r1g.p(str) && !"und".equals(str)) {
                strE = dhe.e(new Locale(str).getDisplayLanguage(localeU));
            }
            if (r1g.p(string)) {
                string = strE;
            } else if (!r1g.p(strE)) {
                string = string + "(" + strE + ")";
            }
            boolean zP = r1g.p(string);
            int i3 = ooeVar2.w0;
            if (zP) {
                string = h0().getString(cic.f, Integer.valueOf(i3 + 1));
            }
            arrayList.add(string);
            if (i3 == ooeVar.w0 && ooeVar2.x0 == ooeVar.x0) {
                i = i2;
            }
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        g00 g00Var = new g00(1, this);
        pc pcVar = ov7Var.a;
        pcVar.p = charSequenceArr;
        pcVar.r = g00Var;
        pcVar.u = i;
        pcVar.t = true;
        String strI0 = i0(cic.r);
        h00 h00Var = new h00(2);
        pcVar.k = strI0;
        pcVar.l = h00Var;
        return ov7Var.a();
    }

    @Override // ru.ok.messages.views.dialogs.FrgDlgChecked
    public final Class o1() {
        return FrgAttachVideo.class;
    }
}
