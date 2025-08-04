package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageButton;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.media.mediabar.ActLocalMedias;
import ru.ok.messages.media.trim.ActTrimVideo;
import ru.ok.messages.media.trim.FrgTrimVideo;
import ru.ok.messages.photoeditor.ActPhotoEditor;
import ru.ok.messages.views.dialogs.ConfirmationDialog;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class xe9 implements rf3 {
    public final /* synthetic */ int a;

    public /* synthetic */ xe9(int i) {
        this.a = i;
    }

    @Override // defpackage.rf3
    public final void accept(Object obj) {
        int i = 2;
        final int i2 = 0;
        final int i3 = 1;
        switch (this.a) {
            case 0:
                vd9 vd9Var = (vd9) obj;
                if (vd9Var.Z1()) {
                    kpa kpaVar = vd9Var.y0;
                    mif mifVarC = kpaVar != null ? kpaVar.c() : new mif();
                    kpa kpaVar2 = vd9Var.y0;
                    bd bdVar = vd9Var.z0;
                    if (kpaVar2 != null && kpaVar2.Y != null) {
                        mifVarC.Y = null;
                        vd9Var.y0 = mifVarC.d();
                        vd9Var.d2();
                        vd9Var.f2(new od9(vd9Var, i3));
                        bdVar.d(0, "TOGGLE_PHOTO_SMOOTH_FILTER");
                        break;
                    } else {
                        bdVar.d(1, "TOGGLE_PHOTO_SMOOTH_FILTER");
                        Uri uriA = kpa.a(vd9Var.y0, vd9Var.X);
                        Uri uriFromFile = Uri.fromFile(vd9Var.B0.a("jpg"));
                        f94 f94Var = vd9Var.C0;
                        f94Var.getClass();
                        f73 f73VarH = new y63(i2, new q34((Object) f94Var, (Object) uriA, (Parcelable) uriFromFile, true, 4)).k(cnc.a()).h(de.a());
                        pn1 pn1Var = new pn1(new qd9(vd9Var, i2), 0, new pd9(vd9Var, mifVarC, uriFromFile, i2));
                        f73VarH.i(pn1Var);
                        vd9Var.H0 = pn1Var;
                        break;
                    }
                }
                break;
            case 1:
                final vd9 vd9Var2 = (vd9) obj;
                vd9Var2.getClass();
                udd.q("vd9", "onCropButtonClicked()");
                if (vd9Var2.Z1()) {
                    vd9Var2.z0.f("LOCAL_MEDIA_CROP");
                    bf5 bf5Var = vd9Var2.B0;
                    final File fileA = bf5Var.a("jpg");
                    String strA = vd9Var2.X.a();
                    kpa kpaVar3 = vd9Var2.y0;
                    Uri uri = kpaVar3 != null ? kpaVar3.Y : null;
                    Uri uri2 = kpaVar3 != null ? kpaVar3.b : null;
                    Uri uri3 = kpaVar3 != null ? kpaVar3.a : null;
                    if (uri3 != null && uri2 == null) {
                        strA = uri3.getPath();
                    }
                    kpa kpaVar4 = vd9Var2.y0;
                    final jw3 jw3Var = kpaVar4 != null ? kpaVar4.c : null;
                    js4Var = kpaVar4 != null ? kpaVar4.o : null;
                    if ((jw3Var != null || uri2 == null) && (jw3Var == null || js4Var == null)) {
                        if (uri != null) {
                            if (uri2 == null) {
                                vd9Var2.b2(uri, fileA, Uri.parse(strA), bf5Var.a("jpg"), jw3Var);
                                break;
                            } else {
                                final Uri uriFromFile2 = Uri.fromFile(bf5Var.a("jpg"));
                                final File fileA2 = bf5Var.a("jpg");
                                final Uri uri4 = Uri.parse(strA);
                                f94 f94Var2 = vd9Var2.C0;
                                f94Var2.getClass();
                                f73 f73VarH2 = new y63(i2, new q34((Object) f94Var2, (Object) uri4, (Parcelable) uriFromFile2, false, 4)).k(cnc.a()).h(de.a());
                                pn1 pn1Var2 = new pn1(new qd9(vd9Var2, i), 0, new j6() { // from class: rd9
                                    @Override // defpackage.j6
                                    public final void run() {
                                        vd9Var2.b2(uriFromFile2, fileA, uri4, fileA2, jw3Var);
                                    }
                                });
                                f73VarH2.i(pn1Var2);
                                vd9Var2.H0 = pn1Var2;
                                break;
                            }
                        }
                    } else if (uri != null) {
                        if (uri2 != null) {
                            vd9Var2.b2(uri, fileA, uri2, bf5Var.a("jpg"), jw3Var);
                            break;
                        } else {
                            strA = uri.getPath();
                        }
                    } else if (uri2 != null) {
                        strA = uri2.getPath();
                    }
                    vd9Var2.b2(Uri.parse(strA), fileA, null, null, jw3Var);
                    break;
                }
                break;
            case 2:
                vd9 vd9Var3 = (vd9) obj;
                vd9Var3.getClass();
                udd.n("vd9", "onTrimButtonClicked");
                tk7 tk7Var = vd9Var3.X;
                if (tk7Var != null && tk7Var.b()) {
                    String str = vd9Var3.X.c;
                    f3f f3fVar = vd9Var3.x0;
                    float f = f3fVar.b;
                    float f2 = vd9Var3.w0;
                    long j = (long) (f * f2);
                    long j2 = (long) (f3fVar.c * f2);
                    ActLocalMedias actLocalMedias = (ActLocalMedias) vd9Var3.c;
                    actLocalMedias.getClass();
                    Uri uri5 = Uri.parse(str);
                    Intent intent = new Intent(actLocalMedias, (Class<?>) ActTrimVideo.class);
                    intent.putExtra("ru.ok.tamtam.extra.VIDEO_URI", uri5);
                    intent.putExtra("ru.ok.tamtam.extra.START_POSITION", j);
                    intent.putExtra("ru.ok.tamtam.extra.END_POSITION", j2);
                    intent.putExtra("ru.ok.tamtam.extra.MUTE", f3fVar.d);
                    actLocalMedias.startActivityForResult(intent, 1);
                    break;
                }
                break;
            case 3:
                vd9 vd9Var4 = (vd9) obj;
                if (vd9Var4.Z1()) {
                    kpa kpaVar5 = vd9Var4.y0;
                    js4 js4Var = kpaVar5 != null ? kpaVar5.o : null;
                    tk7 tk7Var2 = vd9Var4.X;
                    if (kpaVar5 != null && kpaVar5.X != null) {
                        js4Var = js4Var;
                    }
                    Uri uriA2 = kpa.a(kpaVar5, tk7Var2);
                    ActLocalMedias actLocalMedias2 = (ActLocalMedias) vd9Var4.c;
                    actLocalMedias2.getClass();
                    if (uriA2 != null) {
                        Intent intent2 = new Intent(actLocalMedias2, (Class<?>) ActPhotoEditor.class);
                        intent2.putExtra("photo_editor:background_uri", uriA2);
                        if (js4Var != null) {
                            intent2.putExtra("photo_editor:editor_state", js4Var);
                        }
                        intent2.putExtra("photo_editor:draw_sticker_enabled", false);
                        actLocalMedias2.startActivityForResult(intent2, 3);
                        break;
                    } else {
                        Intent intent3 = new Intent(actLocalMedias2, (Class<?>) ActPhotoEditor.class);
                        intent3.putExtra("photo_editor:is_drawing", true);
                        if (js4Var != null) {
                            intent3.putExtra("photo_editor:editor_state", js4Var);
                        }
                        intent3.putExtra("photo_editor:draw_sticker_enabled", false);
                        actLocalMedias2.startActivityForResult(intent3, 3);
                        break;
                    }
                }
                break;
            case 4:
                vd9 vd9Var5 = (vd9) obj;
                vd9Var5.getClass();
                udd.n("vd9", "On mute button clicked");
                f3f f3fVar2 = vd9Var5.x0;
                boolean z = f3fVar2.d;
                final boolean z2 = !z;
                l10 l10VarA = f3fVar2.a();
                l10VarA.d = z2;
                vd9Var5.x0 = l10VarA.a();
                vd9Var5.e2();
                vd9Var5.f2(new t26() { // from class: sd9
                    @Override // defpackage.t26
                    public final Object apply(Object obj2) {
                        nl7 nl7Var = (nl7) obj2;
                        nl7Var.p = z2;
                        return nl7Var;
                    }
                });
                nd9 nd9Var = vd9Var5.c;
                if (nd9Var != null) {
                    ((ActLocalMedias) nd9Var).o0(z, true);
                }
                vd9Var5.z0.d(z2 ? 1 : 0, "MUTE_VIDEO_BEFORE_SEND");
                break;
            case 5:
                ((vd9) obj).c2();
                break;
            case 6:
                ((kf9) obj).V0();
                break;
            case 7:
                ((kf9) obj).J1();
                break;
            case 8:
                ((kf9) obj).I1();
                break;
            case 9:
                de9 de9Var = (de9) obj;
                boolean z3 = !de9Var.C0;
                de9Var.C0 = z3;
                ((jf9) ((ge9) de9Var.b)).C(z3, ((al7) de9Var.Y).j());
                break;
            case 10:
                final de9 de9Var2 = (de9) obj;
                de9Var2.o.f("ACTION_LOCAL_MEDIA_TRIM_APPLY");
                jf9 jf9Var = (jf9) ((ge9) de9Var2.b);
                AppCompatImageButton appCompatImageButton = jf9Var.G0;
                tg tgVar = jf9Var.Z;
                tgVar.g(appCompatImageButton);
                tgVar.j(jf9Var.H0);
                at7.S((ViewGroup) ((View) jf9Var.c));
                long j3 = de9Var2.w0;
                FrgTrimVideo frgTrimVideo = de9Var2.c;
                frgTrimVideo.getClass();
                new mv9(1, new b52(frgTrimVideo, de9Var2.X, j3, 6)).m(cnc.a()).i(de.a()).k(new pn1(new of3() { // from class: ce9
                    @Override // defpackage.of3
                    public final void accept(Object obj2) {
                        switch (i3) {
                            case 0:
                                de9 de9Var3 = de9Var2;
                                long jE = ((al7) de9Var3.Y).e();
                                de9Var3.y0 = jE;
                                if (jE <= de9Var3.x0) {
                                    ((jf9) ((ge9) de9Var3.b)).C0.setPointerPosition(jE);
                                    break;
                                } else {
                                    de9Var3.a2();
                                    break;
                                }
                            default:
                                de9 de9Var4 = de9Var2;
                                long j4 = de9Var4.w0;
                                long j5 = de9Var4.x0;
                                FrgTrimVideo frgTrimVideo2 = de9Var4.c;
                                frgTrimVideo2.getClass();
                                Intent intent4 = new Intent();
                                intent4.putExtra("ru.ok.tamtam.extra.START_POSITION", j4);
                                intent4.putExtra("ru.ok.tamtam.extra.END_POSITION", j5);
                                intent4.putExtra("ru.ok.tamtam.extra.THUMBNAIL_URI", (String) obj2);
                                frgTrimVideo2.h1().setResult(-1, intent4);
                                frgTrimVideo2.s1();
                                frgTrimVideo2.f1();
                                break;
                        }
                    }
                }, 2, new dd9(15)));
                break;
            case 11:
                ((de9) obj).pause();
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                de9 de9Var3 = (de9) obj;
                long j4 = de9Var3.w0;
                long j5 = de9Var3.Z;
                if (j4 != 0 || de9Var3.x0 != j5) {
                    de9Var3.a2();
                    de9Var3.w0 = 0L;
                    de9Var3.x0 = j5;
                    jf9 jf9Var2 = (jf9) ((ge9) de9Var3.b);
                    jf9Var2.C0.setStartPosition(0L);
                    jf9Var2.C0.setEndPosition(de9Var3.x0);
                    jf9Var2.C0.setPointerPosition(de9Var3.w0);
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    jf9Var2.A0.setText(xs7.q(timeUnit.toSeconds(de9Var3.w0)));
                    jf9Var2.B0.setText(xs7.q(timeUnit.toSeconds(de9Var3.x0)));
                    ((al7) de9Var3.Y).p(de9Var3.w0);
                    de9Var3.c2();
                    break;
                }
                break;
            case 13:
                FrgTrimVideo frgTrimVideo2 = ((de9) obj).c;
                frgTrimVideo2.s1();
                frgTrimVideo2.f1();
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                final de9 de9Var4 = (de9) obj;
                ((al7) de9Var4.Y).n();
                tic.b(de9Var4.B0);
                ku9 ku9VarK = ms9.k(30L, 30L, TimeUnit.MILLISECONDS, de.a());
                c97 c97Var = new c97(new of3() { // from class: ce9
                    @Override // defpackage.of3
                    public final void accept(Object obj2) {
                        switch (i2) {
                            case 0:
                                de9 de9Var32 = de9Var4;
                                long jE = ((al7) de9Var32.Y).e();
                                de9Var32.y0 = jE;
                                if (jE <= de9Var32.x0) {
                                    ((jf9) ((ge9) de9Var32.b)).C0.setPointerPosition(jE);
                                    break;
                                } else {
                                    de9Var32.a2();
                                    break;
                                }
                            default:
                                de9 de9Var42 = de9Var4;
                                long j42 = de9Var42.w0;
                                long j52 = de9Var42.x0;
                                FrgTrimVideo frgTrimVideo22 = de9Var42.c;
                                frgTrimVideo22.getClass();
                                Intent intent4 = new Intent();
                                intent4.putExtra("ru.ok.tamtam.extra.START_POSITION", j42);
                                intent4.putExtra("ru.ok.tamtam.extra.END_POSITION", j52);
                                intent4.putExtra("ru.ok.tamtam.extra.THUMBNAIL_URI", (String) obj2);
                                frgTrimVideo22.h1().setResult(-1, intent4);
                                frgTrimVideo22.s1();
                                frgTrimVideo22.f1();
                                break;
                        }
                    }
                }, z3d.k, z3d.i);
                ku9VarK.a(c97Var);
                de9Var4.B0 = c97Var;
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ls4 ls4Var = ((jpa) obj).b;
                ArrayList arrayList = ls4Var.d;
                if (!arrayList.isEmpty()) {
                    w9 w9Var = (w9) rf0.e(arrayList, 1);
                    ps4 ps4Var = ls4Var.a;
                    w9Var.a(ps4Var);
                    arrayList.remove(w9Var);
                    ls4Var.e.add(w9Var);
                    ps4Var.invalidate();
                    ls4Var.b();
                    break;
                }
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((ActPhotoEditor) ((jpa) obj).c).i0();
                break;
            case LangUtils.HASH_SEED /* 17 */:
                ActPhotoEditor actPhotoEditor = (ActPhotoEditor) ((jpa) obj).c;
                if (!((Boolean) actPhotoEditor.c1.getValue()).booleanValue()) {
                    ScheduledSendPickerDialogFragment.r1("ru.ok.messages.photoeditor.ActPhotoEditor", actPhotoEditor.P());
                    break;
                } else {
                    actPhotoEditor.j0(null);
                    break;
                }
            case 18:
                ActPhotoEditor actPhotoEditor2 = (ActPhotoEditor) ((jpa) obj).c;
                actPhotoEditor2.getClass();
                Bundle bundle = new Bundle();
                bundle.putInt("ru.ok.tamtam.extra.CONTENT_RES_ID", cic.i2);
                bundle.putInt("ru.ok.tamtam.extra.POSITIVE_TEXT_RES_ID", cic.l2);
                bundle.putInt("ru.ok.tamtam.extra.NEGATIVE_TEXT_RES_ID", cic.r);
                ConfirmationDialog confirmationDialog = new ConfirmationDialog();
                confirmationDialog.Y0(bundle);
                confirmationDialog.l1(actPhotoEditor2.P(), "ru.ok.messages.views.dialogs.ConfirmationDialog");
                break;
            case 19:
                jpa jpaVar = (jpa) obj;
                ls4 ls4Var2 = jpaVar.b;
                boolean z4 = !ls4Var2.a().o;
                npa npaVar = jpaVar.e;
                npaVar.getClass();
                npa npaVar2 = new npa(npaVar.a, npaVar.b, npaVar.c, npaVar.o, z4, npaVar.Y, npaVar.Z);
                jpaVar.e = npaVar2;
                jpaVar.a.a(npaVar2);
                ls4Var2.a.setDrawStickerEnabled(z4);
                jpaVar.d.a(ls4Var2, ls4Var2.a(), false);
                ActPhotoEditor actPhotoEditor3 = (ActPhotoEditor) jpaVar.c;
                if (!z4) {
                    if (actPhotoEditor3.b1 == null) {
                        actPhotoEditor3.b1 = new e3(((o2a) ((k93) actPhotoEditor3.O0.b)).b());
                    }
                    ((bd) actPhotoEditor3.b1.a).f("DRAW_REGULAR_TAP");
                    break;
                } else {
                    if (actPhotoEditor3.b1 == null) {
                        actPhotoEditor3.b1 = new e3(((o2a) ((k93) actPhotoEditor3.O0.b)).b());
                    }
                    ((bd) actPhotoEditor3.b1.a).f("DRAW_AS_STICKER_TAP");
                    break;
                }
            case 20:
                ((lb0) obj).d = Integer.valueOf(y5c.k0.d);
                break;
            case 21:
                break;
            default:
                Throwable th = (Throwable) obj;
                udd.s("VideoMessageCameraEffect", "Failed init camera effect due to " + th.getLocalizedMessage(), th);
                break;
        }
    }
}
