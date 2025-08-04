package ru.ok.messages.media.crop;

import android.net.Uri;
import android.os.Bundle;
import defpackage.jw3;
import defpackage.kjd;
import defpackage.r5;
import defpackage.wce;
import defpackage.wf8;
import defpackage.yqb;
import defpackage.zrb;

/* loaded from: classes2.dex */
public class ActTamCropImage extends r5 {
    public wf8 Y0;

    @Override // defpackage.r5
    public final String Z() {
        return null;
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(zrb.act_tam_crop_image);
        f0(this.Y0.L);
        findViewById(yqb.act_tam_crop_image__root).setBackgroundColor(t().m);
        if (bundle == null) {
            Uri uri = (Uri) getIntent().getParcelableExtra("ru.ok.tamtam.extra.SOURCE_URI");
            Uri uri2 = (Uri) getIntent().getParcelableExtra("ru.ok.tamtam.extra.RESULT_URI");
            Uri uri3 = (Uri) getIntent().getParcelableExtra("ru.ok.tamtam.extra.ADDITIONAL_SOURCE_URI");
            Uri uri4 = (Uri) getIntent().getParcelableExtra("ru.ok.tamtam.extra.ADDITIONAL_RESULT_URI");
            jw3 jw3Var = (jw3) getIntent().getParcelableExtra("ru.ok.tamtam.extra.CROP_STATE");
            boolean booleanExtra = getIntent().getBooleanExtra("ru.ok.tamtam.extra.SAVE_AS_PNG", false);
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("ru.ok.tamtam.extra.SOURCE_URI", uri);
            bundle2.putParcelable("ru.ok.tamtam.extra.RESULT_URI", uri2);
            bundle2.putParcelable("ru.ok.tamtam.extra.ADDITIONAL_SOURCE_URI", uri3);
            bundle2.putParcelable("ru.ok.tamtam.extra.ADDITIONAL_RESULT_URI", uri4);
            bundle2.putParcelable("ru.ok.tamtam.extra.CROP_STATE", jw3Var);
            bundle2.putBoolean("ru.ok.tamtam.extra.SAVE_AS_PNG", booleanExtra);
            FrgTamCropImage frgTamCropImage = new FrgTamCropImage();
            frgTamCropImage.Y0(bundle2);
            kjd.c(P(), yqb.act_tam_crop_image__container, frgTamCropImage, "ru.ok.messages.media.crop.FrgTamCropImage");
        }
    }

    @Override // defpackage.r5, defpackage.the
    public final wce t() {
        if (this.Y0 == null) {
            this.Y0 = wf8.e0;
        }
        return this.Y0;
    }
}
