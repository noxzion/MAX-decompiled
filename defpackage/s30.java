package defpackage;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes2.dex */
public final class s30 implements zwc {
    public Object X;
    public Object Y;
    public Object a;
    public Object b;
    public Object c;
    public Object o;

    public s30(Context context, r30 r30Var) {
        this.a = context;
        this.b = r30Var;
        this.c = s30.class.getName();
        final int i = 0;
        this.o = new dbc(new s16(this) { // from class: q30
            public final /* synthetic */ s30 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new an(2, this.b);
                    default:
                        return (AudioManager) ((Context) this.b.a).getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                }
            }
        });
        final int i2 = 1;
        this.X = new r7e(new s16(this) { // from class: q30
            public final /* synthetic */ s30 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new an(2, this.b);
                    default:
                        return (AudioManager) ((Context) this.b.a).getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                }
            }
        });
    }

    public static boolean f(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList i(Context context, int i) {
        int iC = vhe.c(context, ylb.colorControlHighlight);
        int iB = vhe.b(context, ylb.colorButtonNormal);
        int[] iArr = vhe.b;
        int[] iArr2 = vhe.d;
        int iF = j33.f(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, vhe.c, vhe.f}, new int[]{iB, iF, j33.f(iC, i), i});
    }

    public static LayerDrawable k(mbc mbcVar, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableF = mbcVar.f(context, eob.abc_star_black_48dp);
        Drawable drawableF2 = mbcVar.f(context, eob.abc_star_half_black_48dp);
        if ((drawableF instanceof BitmapDrawable) && drawableF.getIntrinsicWidth() == dimensionPixelSize && drawableF.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableF;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableF.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableF.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableF2 instanceof BitmapDrawable) && drawableF2.getIntrinsicWidth() == dimensionPixelSize && drawableF2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableF2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableF2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableF2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static void q(Drawable drawable, int i) {
        drawable.mutate().setColorFilter(gn.c(i, gn.b));
    }

    public static qod r(s30 s30Var, i26 i26Var) {
        String str = "job-" + ((AtomicInteger) s30Var.Y).getAndIncrement();
        qod qodVarE = xs7.E((ou3) s30Var.a, null, ru3.b, i26Var, 1);
        x37 x37Var = new x37(str, qodVarE);
        ((ConcurrentHashMap) s30Var.X).put(str, qodVarE);
        ((hcd) s30Var.o).g(x37Var);
        ((i26) s30Var.b).invoke((String) s30Var.c, "Adding for queue job=".concat(str));
        return qodVarE;
    }

    @Override // defpackage.zwc
    public void a(hwc hwcVar) {
        ((hcd) this.c).g(hwcVar);
    }

    @Override // defpackage.zwc
    public void b(jwc jwcVar) {
        boolean z = jwcVar instanceof hwc;
        s16 s16Var = (s16) this.a;
        if (!z) {
            s16Var.invoke();
            return;
        }
        Object value = ((t0c) this.Y).a.getValue();
        dxa dxaVar = value instanceof dxa ? (dxa) value : null;
        if (dxaVar != null && ((hwc) jwcVar).c == dxaVar.b) {
            s16Var.invoke();
        } else {
            ((gy9) ((pk) ((t97) this.b).getValue())).I(1, ((hwc) jwcVar).c, null, null, null, null, null, null);
            s16Var.invoke();
        }
    }

    @Override // defpackage.zwc
    public t0c c() {
        return (t0c) this.Y;
    }

    @Override // defpackage.zwc
    public void d(mi9 mi9Var) {
        ((grd) this.X).m(null, new dxa(mi9Var.a, mi9Var.b, mi9Var.c));
    }

    @Override // defpackage.zwc
    public s0c e() {
        return (s0c) this.o;
    }

    @Override // defpackage.zwc
    public ghe g() {
        return new ghe(utb.oneme_login_neuro_avatars_profile_title, utb.oneme_login_neuro_avatars_profile_description, utb.oneme_login_neuro_avatars_save_button);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.y37
            if (r0 == 0) goto L13
            r0 = r6
            y37 r0 = (defpackage.y37) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            y37 r0 = new y37
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.util.Iterator r5 = r0.X
            java.util.concurrent.ConcurrentHashMap r2 = r0.o
            defpackage.wx3.H(r6)
            goto L77
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            defpackage.wx3.H(r6)
            java.lang.Object r6 = r5.X
            java.util.concurrent.ConcurrentHashMap r6 = (java.util.concurrent.ConcurrentHashMap) r6
            int r2 = r6.size()
            java.lang.String r4 = "Cancelling all jobs in queue="
            java.lang.String r2 = defpackage.wn6.h(r2, r4)
            java.lang.Object r4 = r5.b
            i26 r4 = (defpackage.i26) r4
            java.lang.Object r5 = r5.c
            java.lang.String r5 = (java.lang.String) r5
            r4.invoke(r5, r2)
            java.util.Set r5 = r6.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L57:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L6e
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            g37 r2 = (defpackage.g37) r2
            r4 = 0
            r2.cancel(r4)
            goto L57
        L6e:
            java.util.Set r5 = r6.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r2 = r6
        L77:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L96
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getValue()
            g37 r6 = (defpackage.g37) r6
            r0.o = r2
            r0.X = r5
            r0.w0 = r3
            java.lang.Object r6 = r6.join(r0)
            if (r6 != r1) goto L77
            return r1
        L96:
            r2.clear()
            jue r5 = defpackage.jue.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s30.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public ArrayList j() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList((LinkedHashSet) this.c);
        }
        return arrayList;
    }

    public ArrayList l() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.b) {
            arrayList = new ArrayList();
            arrayList.addAll(j());
            synchronized (this.b) {
                arrayList2 = new ArrayList((LinkedHashSet) this.X);
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public ColorStateList m(Context context, int i) {
        if (i == eob.abc_edit_text_material) {
            return d8.r(context, lmb.abc_tint_edittext);
        }
        if (i == eob.abc_switch_track_mtrl_alpha) {
            return d8.r(context, lmb.abc_tint_switch_track);
        }
        if (i != eob.abc_switch_thumb_material) {
            if (i == eob.abc_btn_default_mtrl_shape) {
                return i(context, vhe.c(context, ylb.colorButtonNormal));
            }
            if (i == eob.abc_btn_borderless_material) {
                return i(context, 0);
            }
            if (i == eob.abc_btn_colored_material) {
                return i(context, vhe.c(context, ylb.colorAccent));
            }
            if (i == eob.abc_spinner_mtrl_am_alpha || i == eob.abc_spinner_textfield_background_material) {
                return d8.r(context, lmb.abc_tint_spinner);
            }
            if (f(i, (int[]) this.b)) {
                return vhe.d(context, ylb.colorControlNormal);
            }
            if (f(i, (int[]) this.X)) {
                return d8.r(context, lmb.abc_tint_default);
            }
            if (f(i, (int[]) this.Y)) {
                return d8.r(context, lmb.abc_tint_btn_checkable);
            }
            if (i == eob.abc_seekbar_thumb_material) {
                return d8.r(context, lmb.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = vhe.d(context, ylb.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = vhe.b;
            iArr2[0] = vhe.b(context, ylb.colorSwitchThumbNormal);
            iArr[1] = vhe.e;
            iArr2[1] = vhe.c(context, ylb.colorControlActivated);
            iArr[2] = vhe.f;
            iArr2[2] = vhe.c(context, ylb.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = vhe.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = vhe.e;
            iArr2[1] = vhe.c(context, ylb.colorControlActivated);
            iArr[2] = vhe.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void n(int i) {
        Object[] objArr = {Integer.valueOf(i)};
        String str = (String) this.c;
        udd.p(str, "On audio focus change, %d", objArr);
        r30 r30Var = (r30) this.b;
        if (i == -3) {
            if (!r30Var.a() || r30Var.e() <= 0.0f) {
                return;
            }
            udd.q(str, "Player. Audio Focus. Focus changed: AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK. Setting volume to 0.2");
            r30Var.g(0.2f);
            return;
        }
        if (i == -2) {
            if (!r30Var.a() || r30Var.e() <= 0.0f) {
                return;
            }
            udd.q(str, "Player. Audio Focus. Focus changed: AUDIOFOCUS_LOSS_TRANSIENT. Pausing current player");
            r30Var.pause();
            return;
        }
        if (i == -1) {
            udd.q(str, "onAudioFocusChange: AUDIOFOCUS_LOSS");
            if (!r30Var.a() || r30Var.e() <= 0.0f) {
                return;
            }
            udd.q(str, "Player. Audio Focus. Focus changed: AUDIOFOCUS_LOSS. Stop");
            r30Var.pause();
            return;
        }
        if (i != 1) {
            return;
        }
        if (!r30Var.a()) {
            udd.q(str, "Player. Audio Focus. Focus changed: AUDIOFOCUS_GAIN. Resuming player");
            r30Var.play();
        }
        float fE = r30Var.e();
        if (fE <= 0.0f || fE >= 1.0f) {
            return;
        }
        udd.q(str, "Player. Audio Focus. Focus changed: AUDIOFOCUS_GAIN. Volume up");
        r30Var.g(1.0f);
    }

    public void o() {
        AudioFocusRequest audioFocusRequest = (AudioFocusRequest) this.Y;
        if (audioFocusRequest == null) {
            return;
        }
        this.Y = null;
        udd.q((String) this.c, "Release audio focus");
        dbc dbcVar = (dbc) this.o;
        if (dbcVar.a()) {
            ((Context) this.a).unregisterReceiver((BroadcastReceiver) dbcVar.getValue());
            dbcVar.b();
        }
        ((AudioManager) ((r7e) this.X).getValue()).abandonAudioFocusRequest(audioFocusRequest);
    }

    public void p(int i) {
        r30 r30Var = (r30) this.b;
        if (r30Var.e() <= 0.0f || !r30Var.a()) {
            return;
        }
        dbc dbcVar = (dbc) this.o;
        boolean zA = dbcVar.a();
        Context context = (Context) this.a;
        if (zA) {
            context.unregisterReceiver((BroadcastReceiver) dbcVar.getValue());
            dbcVar.b();
        }
        context.registerReceiver((BroadcastReceiver) dbcVar.getValue(), new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(1).setOnAudioFocusChangeListener(r30Var).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(i).build()).build();
        this.Y = audioFocusRequestBuild;
        udd.q((String) this.c, "Request audio focus");
        ((AudioManager) ((r7e) this.X).getValue()).requestAudioFocus(audioFocusRequestBuild);
    }

    public s30() {
        this.a = new int[]{eob.abc_textfield_search_default_mtrl_alpha, eob.abc_textfield_default_mtrl_alpha, eob.abc_ab_share_pack_mtrl_alpha};
        this.b = new int[]{eob.abc_ic_commit_search_api_mtrl_alpha, eob.abc_seekbar_tick_mark_material, eob.abc_ic_menu_share_mtrl_alpha, eob.abc_ic_menu_copy_mtrl_am_alpha, eob.abc_ic_menu_cut_mtrl_alpha, eob.abc_ic_menu_selectall_mtrl_alpha, eob.abc_ic_menu_paste_mtrl_am_alpha};
        this.c = new int[]{eob.abc_textfield_activated_mtrl_alpha, eob.abc_textfield_search_activated_mtrl_alpha, eob.abc_cab_background_top_mtrl_alpha, eob.abc_text_cursor_material, eob.abc_text_select_handle_left_mtrl, eob.abc_text_select_handle_middle_mtrl, eob.abc_text_select_handle_right_mtrl};
        this.o = new int[]{eob.abc_popup_background_mtrl_mult, eob.abc_cab_background_internal_bg, eob.abc_menu_hardkey_panel_mtrl_mult};
        this.X = new int[]{eob.abc_tab_indicator_material, eob.abc_textfield_search_material};
        this.Y = new int[]{eob.abc_btn_check_material, eob.abc_btn_radio_material, eob.abc_btn_check_material_anim, eob.abc_btn_radio_material_anim};
    }
}
