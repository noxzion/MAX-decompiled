package ru.ok.messages.photoeditor;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import defpackage.a06;
import defpackage.a6;
import defpackage.at7;
import defpackage.bd4;
import defpackage.c6;
import defpackage.cic;
import defpackage.e3;
import defpackage.i6g;
import defpackage.ipa;
import defpackage.is4;
import defpackage.jpa;
import defpackage.js4;
import defpackage.k93;
import defpackage.kp;
import defpackage.ls4;
import defpackage.nd4;
import defpackage.npa;
import defpackage.o2a;
import defpackage.obc;
import defpackage.oc3;
import defpackage.pn1;
import defpackage.ppa;
import defpackage.ps4;
import defpackage.r5;
import defpackage.r7e;
import defpackage.sd0;
import defpackage.tic;
import defpackage.ubc;
import defpackage.wce;
import defpackage.wf8;
import defpackage.xce;
import defpackage.yqb;
import defpackage.yzc;
import defpackage.zg4;
import defpackage.zhc;
import defpackage.zrb;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ru.ok.messages.views.dialogs.ConfirmationDialog;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.tamtam.photoeditor.view.EditorSurfaceViewContainer;

/* loaded from: classes2.dex */
public class ActPhotoEditor extends r5 implements ipa, oc3 {
    public static final /* synthetic */ int d1 = 0;
    public jpa Y0;
    public wf8 Z0;
    public boolean a1;
    public e3 b1;
    public final r7e c1 = new r7e(new c6(1, this));

    @Override // defpackage.oc3
    public final void S(Bundle bundle) {
        if (bundle != null && bundle.getBoolean("photo_editor:cancel_dialog")) {
            setResult(0);
            finish();
            return;
        }
        jpa jpaVar = this.Y0;
        ls4 ls4Var = jpaVar.b;
        ps4 ps4Var = ls4Var.a;
        List<is4> layers = ps4Var.getLayers();
        for (int size = layers.size() - 1; size >= 0; size--) {
            is4 is4Var = layers.get(size);
            if (!(is4Var instanceof sd0)) {
                ps4Var.a.remove(is4Var);
                ps4Var.invalidate();
            }
        }
        ls4Var.b();
        npa npaVar = jpaVar.e;
        npaVar.getClass();
        npa npaVar2 = new npa(false, false, false, npaVar.o, npaVar.X, true, npaVar.Z);
        jpaVar.e = npaVar2;
        jpaVar.a.a(npaVar2);
    }

    @Override // defpackage.r5
    public final String Z() {
        return "EDIT_IMAGE";
    }

    public final void i0() {
        if (!this.Y0.b.h) {
            setResult(0);
            finish();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("photo_editor:cancel_dialog", true);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("ru.ok.tamtam.extra.CONTENT_RES_ID", cic.k2);
        bundle2.putInt("ru.ok.tamtam.extra.POSITIVE_TEXT_RES_ID", cic.j2);
        bundle2.putInt("ru.ok.tamtam.extra.NEGATIVE_TEXT_RES_ID", cic.r);
        bundle2.putBundle("ru.ok.tamtam.extra.DATA", bundle);
        ConfirmationDialog confirmationDialog = new ConfirmationDialog();
        confirmationDialog.Y0(bundle2);
        confirmationDialog.l1(P(), "ru.ok.messages.views.dialogs.ConfirmationDialog");
    }

    public final void j0(nd4 nd4Var) {
        int iHeight;
        js4 js4VarA = this.Y0.b.a();
        if (js4VarA.a.isEmpty()) {
            js4VarA = null;
        }
        boolean z = js4VarA != null && js4VarA.o;
        jpa jpaVar = this.Y0;
        boolean z2 = this.a1 && !z;
        ls4 ls4Var = jpaVar.b;
        Rect bounds = ls4Var.a.getBounds();
        int iWidth = 2000;
        if (bounds.width() > bounds.height()) {
            iHeight = (int) ((bounds.height() / bounds.width()) * 2000);
        } else {
            iWidth = (int) ((bounds.width() / bounds.height()) * 2000);
            iHeight = 2000;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
        ps4 ps4Var = ls4Var.a;
        Rect resultBounds = ps4Var.getResultBounds();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        for (is4 is4Var : ps4Var.getLayers()) {
            if (is4Var instanceof sd0) {
                if (z2) {
                    sd0 sd0Var = (sd0) is4Var;
                    sd0Var.getClass();
                    int width = canvas.getWidth();
                    int height = canvas.getHeight();
                    Drawable drawable = sd0Var.a;
                    drawable.setBounds(0, 0, width, height);
                    drawable.draw(canvas);
                }
                canvas.scale(iWidth / resultBounds.width(), iHeight / resultBounds.height());
                canvas.translate(-resultBounds.left, -resultBounds.top);
            } else {
                is4Var.draw(canvas);
            }
        }
        if (z) {
            yzc yzcVar = ((o2a) ((k93) this.O0.b)).n().b;
            yzcVar.getClass();
            bitmapCreateBitmap = at7.K((int) yzcVar.o(PmsKey.f78minstickersize, 432), (int) yzcVar.o(PmsKey.f69maxstickersize, 512), bitmapCreateBitmap);
        }
        Intent intent = new Intent();
        File fileQ = ((o2a) ((k93) this.O0.b)).h().q(UUID.randomUUID().toString() + ".png");
        try {
            at7.N(fileQ.getPath(), bitmapCreateBitmap, 100, Bitmap.CompressFormat.PNG);
            intent.putExtra("photo_editor:result_uri", Uri.fromFile(fileQ));
            intent.putExtra("photo_editor:editor_state", js4VarA);
            intent.putExtra("photo_editor:delayed_attrs", nd4Var);
            setResult(-1, intent);
            finish();
        } catch (Exception unused) {
            int i = cic.D;
            Handler handler = a06.h;
            a06.H(0, this, getString(i));
            setResult(0);
            finish();
        }
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onBackPressed() {
        if (this.Y0.b.h) {
            i0();
        } else {
            super.onBackPressed();
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        i6g i6gVar;
        super.onCreate(bundle);
        f0(this.Z0.L);
        setContentView(zrb.act_photo_editor);
        this.a1 = getIntent().getBooleanExtra("photo_editor:is_drawing", false);
        wce wceVarC = ((xce) ((o2a) ((k93) this.O0.b)).getAccessor().c(xce.class)).c();
        ps4 editorSurfaceView = ((EditorSurfaceViewContainer) findViewById(yqb.act_photo_editor__editor)).getEditorSurfaceView();
        if (!this.a1) {
            editorSurfaceView.setBackgroundColor(this.Z0.m);
        } else if (wceVarC.c) {
            editorSurfaceView.setBackgroundColor(wceVarC.m);
        } else {
            editorSurfaceView.setBackgroundColor(-1);
        }
        ppa ppaVar = new ppa(findViewById(yqb.act_photo_editor__root), ((o2a) ((k93) this.O0.b)).n().c);
        Uri uri = (Uri) getIntent().getParcelableExtra("photo_editor:background_uri");
        if (uri != null) {
            i6g i6gVar2 = new i6g();
            i6gVar2.a = uri;
            i6gVar2.c = null;
            i6gVar2.b = 0;
            i6gVar = i6gVar2;
        } else {
            i6g i6gVar3 = new i6g();
            i6gVar3.b = -1;
            i6gVar3.a = null;
            i6gVar3.c = null;
            i6gVar = i6gVar3;
        }
        int i = wceVarC.c ? zhc.c : zhc.d;
        Resources resources = getResources();
        ThreadLocal threadLocal = ubc.a;
        Drawable drawableA = obc.a(resources, i, null);
        if (drawableA == null) {
            throw new IllegalStateException("backgroundDrawable cannot be null");
        }
        i6g i6gVar4 = new i6g();
        i6gVar4.c = drawableA;
        i6gVar4.a = null;
        i6gVar4.b = 0;
        bd4 bd4Var = new bd4(this, getResources(), ((o2a) ((k93) this.O0.b)).q(), i6gVar, i6gVar4);
        js4 js4Var = getIntent().hasExtra("photo_editor:editor_state") ? (js4) getIntent().getParcelableExtra("photo_editor:editor_state") : null;
        boolean booleanExtra = getIntent().getBooleanExtra("photo_editor:start_from_draw_sticker", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("photo_editor:draw_sticker_enabled", false);
        ls4 ls4Var = new ls4(editorSurfaceView);
        r7e r7eVar = this.c1;
        this.Y0 = new jpa(ppaVar, ls4Var, this, bd4Var, js4Var, booleanExtra2, booleanExtra, ((Boolean) r7eVar.getValue()).booleanValue());
        int i2 = ppa.B0[6];
        kp kpVar = ppaVar.c;
        ppaVar.c(kpVar.g.getInt("app.editor.color", i2));
        ppaVar.b.getContext();
        int i3 = kpVar.g.getInt("app.editor.width", zg4.a(8.0f));
        if (i3 > 0) {
            float f = i3;
            ppaVar.x0.setBrushWidth(f);
            Iterator it = ppaVar.a.iterator();
            while (it.hasNext()) {
                ((jpa) it.next()).b.g = f;
            }
            kpVar.j((int) f, "app.editor.width");
        }
        if (bundle != null) {
            jpa jpaVar = this.Y0;
            jpaVar.getClass();
            if (bundle.containsKey("ru.ok.tamtam.extra.EDITOR_STATE")) {
                jpaVar.d.a(jpaVar.b, (js4) bundle.getParcelable("ru.ok.tamtam.extra.EDITOR_STATE"), true);
            }
            if (bundle.containsKey("ru.ok.tamtam.extra.EDITOR_VIEW_STATE")) {
                npa npaVar = (npa) bundle.getParcelable("ru.ok.tamtam.extra.EDITOR_VIEW_STATE");
                jpaVar.e = npaVar;
                jpaVar.a.a(npaVar);
            }
        }
        if (((Boolean) r7eVar.getValue()).booleanValue()) {
            return;
        }
        ScheduledSendPickerDialogFragment.q1("ru.ok.messages.photoeditor.ActPhotoEditor", P(), this, new a6(1, this));
    }

    @Override // defpackage.r5, defpackage.im, androidx.fragment.app.b, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        tic.b((pn1) this.Y0.d.Y);
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        jpa jpaVar = this.Y0;
        bundle.putParcelable("ru.ok.tamtam.extra.EDITOR_STATE", jpaVar.b.a());
        bundle.putParcelable("ru.ok.tamtam.extra.EDITOR_VIEW_STATE", jpaVar.e);
    }

    @Override // defpackage.r5, defpackage.the
    public final wce t() {
        if (this.Z0 == null) {
            this.Z0 = wf8.e0;
        }
        return this.Z0;
    }
}
