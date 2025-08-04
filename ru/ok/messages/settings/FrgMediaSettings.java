package ru.ok.messages.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import defpackage.a6;
import defpackage.bd;
import defpackage.cic;
import defpackage.cnc;
import defpackage.de;
import defpackage.e4d;
import defpackage.ed3;
import defpackage.ed5;
import defpackage.eja;
import defpackage.h30;
import defpackage.hvf;
import defpackage.hy5;
import defpackage.jjd;
import defpackage.k93;
import defpackage.kp;
import defpackage.mnc;
import defpackage.o2a;
import defpackage.o2f;
import defpackage.tv0;
import defpackage.uv0;
import defpackage.wia;
import defpackage.yqb;
import java.util.ArrayList;
import org.apache.http.HttpStatus;
import ru.ok.messages.views.dialogs.LoadMediaDialog;
import ru.ok.messages.views.dialogs.VideoCompressionModeDialog;

/* loaded from: classes2.dex */
public class FrgMediaSettings extends FrgBaseSettings implements tv0 {
    public kp I1;
    public ed3 J1;
    public bd K1;
    public volatile String L1 = "";
    public uv0 M1;

    @Override // defpackage.tv0
    public final void G() {
    }

    @Override // defpackage.tv0
    public final void J() {
    }

    @Override // defpackage.tv0
    public final void L() {
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        this.M1.b();
        ((o2a) ((k93) this.t1.b)).m().f(mnc.SETTINGS_MEDIA, eja.e);
    }

    @Override // androidx.fragment.app.a
    public final void P0(View view, Bundle bundle) {
        d0().f0("VideoCompressionModeDialog:result:request", this, new o2f(null, new a6(3, this), 0));
    }

    @Override // defpackage.tv0
    public final void U() {
    }

    @Override // defpackage.tv0
    public final void e(ArrayList arrayList) {
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return "SETTINGS_MEDIA";
    }

    @Override // defpackage.tv0
    public final void l(String str) {
        this.L1 = str;
        if (this.s1) {
            w1();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final void m1(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 101) {
            int intExtra = intent.getIntExtra("ru.ok.tamtam.extra.SETTING_ID", 0);
            int intExtra2 = intent.getIntExtra("ru.ok.tamtam.extra.RESULT_ITEM", -1);
            if (intExtra == yqb.setting_media_photo) {
                this.I1.j(intExtra2, "app.media.load.photo");
            } else if (intExtra == yqb.setting_media_gif) {
                this.I1.j(intExtra2, "app.media.load.gif");
            } else if (intExtra == yqb.setting_media_audio) {
                this.I1.j(intExtra2, "app.media.load.audio");
            } else if (intExtra == yqb.setting_media_stickers) {
                this.I1.j(intExtra2, "app.media.load.stickers");
            } else if (intExtra == yqb.setting_media_auto_play_video) {
                this.K1.d(intExtra2, "VIDEO_AUTO_PLAY_LOAD_TYPE_CHANGE");
                this.I1.j(intExtra2, "app.video.auto.play");
            }
            w1();
        }
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final ArrayList s1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e4d(0, i0(cic.Y0), "", null, null, 3));
        arrayList.add(e4d.a(yqb.setting_media_photo, i0(cic.p1), x1(this.I1.g.getInt("app.media.load.photo", 0), yqb.setting_media_photo)));
        int i = yqb.setting_media_gif;
        int i2 = cic.l1;
        arrayList.add(e4d.a(i, i0(i2), x1(this.I1.g.getInt("app.media.load.gif", 0), yqb.setting_media_gif)));
        arrayList.add(e4d.a(yqb.setting_media_audio, i0(cic.X0), x1(this.I1.g.getInt("app.media.load.audio", 0), yqb.setting_media_audio)));
        e4d e4dVar = new e4d(yqb.setting_media_roaming, i0(cic.q1), this.I1.m() ? i0(cic.t1) : i0(cic.s1), null, Boolean.valueOf(this.I1.m()), 2);
        e4dVar.Z = true;
        arrayList.add(e4dVar);
        arrayList.add(new e4d(0, i0(cic.Z0), "", null, null, 3));
        e4d e4dVarA = e4d.a(yqb.setting_media_auto_play_video, i0(cic.A), x1(this.I1.g.getInt("app.video.auto.play", 1), yqb.setting_media_auto_play_video));
        e4dVarA.Z = true;
        arrayList.add(e4dVarA);
        arrayList.add(new e4d(yqb.setting_media_auto_play_gif, i0(i2), "", null, Boolean.valueOf(this.I1.g.getBoolean("app.media.autoplay.gif", true)), 2));
        arrayList.add(new e4d(0, i0(cic.i1), "", null, null, 3));
        e4d e4dVarA2 = e4d.a(yqb.setting_media_video_auto_compress, i0(cic.j1), this.I1.p().a.a);
        e4dVarA2.Z = true;
        arrayList.add(e4dVarA2);
        arrayList.add(new e4d(yqb.setting_media_caching_setting, i0(cic.e1), "", this.L1, null, 1));
        return arrayList;
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final String t1() {
        return i0(cic.G0);
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final void u1(int i) {
        if (i == yqb.setting_media_photo || i == yqb.setting_media_video || i == yqb.setting_media_gif || i == yqb.setting_media_audio || i == yqb.setting_media_stickers || i == yqb.setting_media_auto_play_video) {
            LoadMediaDialog loadMediaDialog = new LoadMediaDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("ru.ok.tamtam.extra.SETTING_ID", i);
            loadMediaDialog.Y0(bundle);
            loadMediaDialog.c1(HttpStatus.SC_SWITCHING_PROTOCOLS, this);
            loadMediaDialog.l1(this.J0, "ru.ok.messages.views.dialogs.LoadMediaDialog");
            return;
        }
        if (i == yqb.setting_media_video_auto_compress) {
            VideoCompressionModeDialog videoCompressionModeDialog = new VideoCompressionModeDialog();
            videoCompressionModeDialog.Y0(jjd.j(new wia("ru.ok.tamtam.extra.SETTING_ID", Integer.valueOf(i))));
            videoCompressionModeDialog.l1(d0(), "ru.ok.messages.settings.FrgBaseSettings");
        } else if (i == yqb.setting_media_caching_setting) {
            Context contextE0 = e0();
            int i2 = yqb.setting_media_caching;
            int i3 = ActSettings.Z0;
            Intent intent = new Intent(contextE0, (Class<?>) ActSettings.class);
            intent.putExtra("ru.ok.tamtam.extra.SETTING_ID", i2);
            intent.putExtra("ru.ok.tamtam.extra.SHOW_PUSH_ALERT", false);
            contextE0.startActivity(intent);
        }
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final void v1(int i, Object obj) {
        if (i == yqb.setting_media_gallery_auto_save) {
            this.I1.i("app.media.save.to.gallery", ((Boolean) obj).booleanValue());
            return;
        }
        if (i == yqb.setting_media_auto_play_gif) {
            this.I1.i("app.media.autoplay.gif", ((Boolean) obj).booleanValue());
        } else if (i == yqb.setting_media_roaming) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            this.I1.i("app.media.load.roaming", zBooleanValue);
            this.K1.g("ROAMING_SWITCH", zBooleanValue ? "1" : "0");
            w1();
        }
    }

    @Override // ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        this.I1 = ((o2a) ((k93) this.t1.b)).n().c;
        ((o2a) ((k93) this.t1.b)).n();
        this.J1 = (ed3) ((o2a) ((k93) this.t1.b)).getAccessor().c(ed3.class);
        this.K1 = ((o2a) ((k93) this.t1.b)).b();
        this.M1 = new uv0((ed5) this.u1.getAccessor().c(ed5.class), (h30) ((o2a) ((k93) this.t1.b)).getAccessor().c(h30.class), new hvf(e0()), this.u1.u(), cnc.a(), de.a(), new hy5(3, this), this);
    }

    public final String x1(int i, int i2) {
        if (i == -1) {
            return i2 == yqb.setting_media_auto_play_video ? i0(cic.a1) : i0(cic.k1);
        }
        String str = "";
        if (i != 0) {
            return i != 1 ? "" : i0(cic.n1);
        }
        if (!this.I1.m() && this.J1.g()) {
            str = " " + i0(cic.r1);
        }
        return i0(cic.V0) + str;
    }
}
