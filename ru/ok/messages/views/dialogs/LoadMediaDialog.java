package ru.ok.messages.views.dialogs;

import android.app.Dialog;
import androidx.fragment.app.DialogFragment;
import defpackage.cic;
import defpackage.g00;
import defpackage.ov7;
import defpackage.pc;
import defpackage.yqb;

/* loaded from: classes2.dex */
public class LoadMediaDialog extends DialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        ov7 ov7Var = new ov7(V0());
        pc pcVar = ov7Var.a;
        pcVar.n = this;
        int i = U0().getInt("ru.ok.tamtam.extra.SETTING_ID");
        if (i == yqb.setting_media_photo) {
            ov7Var.e(i0(cic.o1));
        } else if (i == yqb.setting_media_video) {
            ov7Var.e(i0(cic.v1));
        } else if (i == yqb.setting_media_gif) {
            ov7Var.e(i0(cic.m1));
        } else if (i == yqb.setting_media_audio) {
            ov7Var.e(i0(cic.W0));
        } else if (i == yqb.setting_media_stickers) {
            ov7Var.e(i0(cic.u1));
        } else if (i == yqb.setting_media_auto_play_video) {
            ov7Var.e(i0(cic.b1));
        }
        CharSequence[] charSequenceArr = {i0(cic.V0), i0(cic.n1), i == yqb.setting_media_auto_play_video ? i0(cic.a1) : i0(cic.k1)};
        g00 g00Var = new g00(3, this);
        pcVar.p = charSequenceArr;
        pcVar.r = g00Var;
        return ov7Var.a();
    }
}
