package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class jb8 extends fn {
    public static final /* synthetic */ int i1 = 0;
    public final ArrayList A0;
    public final ArrayList B0;
    public final Context C0;
    public boolean D0;
    public boolean E0;
    public long F0;
    public final fx G0;
    public RecyclerView H0;
    public hb8 I0;
    public ib8 J0;
    public HashMap K0;
    public xb8 L0;
    public HashMap M0;
    public boolean N0;
    public boolean O0;
    public boolean P0;
    public ImageButton Q0;
    public Button R0;
    public ImageView S0;
    public View T0;
    public ImageView U0;
    public TextView V0;
    public TextView W0;
    public String X0;
    public final yb8 Y;
    public MediaControllerCompat Y0;
    public final ga8 Z;
    public final db8 Z0;
    public MediaDescriptionCompat a1;
    public cb8 b1;
    public Bitmap c1;
    public Uri d1;
    public boolean e1;
    public Bitmap f1;
    public int g1;
    public final boolean h1;
    public qb8 w0;
    public xb8 x0;
    public final ArrayList y0;
    public final ArrayList z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public jb8(Context context) {
        boolean z = false;
        ContextThemeWrapper contextThemeWrapperA = fc8.a(context, false);
        super(contextThemeWrapperA, fc8.b(contextThemeWrapperA));
        this.w0 = qb8.c;
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.G0 = new fx(10, this);
        Context context2 = getContext();
        this.C0 = context2;
        this.Y = yb8.d(context2);
        if (yb8.d != null) {
            yb8.c().getClass();
            z = true;
        }
        this.h1 = z;
        this.Z = new ga8(this, 4);
        yb8.b();
        this.x0 = yb8.c().f();
        this.Z0 = new db8(this);
        i();
    }

    public final void g(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            xb8 xb8Var = (xb8) list.get(size);
            if (xb8Var.d() || !xb8Var.g || !xb8Var.h(this.w0) || this.x0 == xb8Var) {
                list.remove(size);
            }
        }
    }

    public final void h() {
        MediaDescriptionCompat mediaDescriptionCompat = this.a1;
        Bitmap iconBitmap = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getIconBitmap();
        MediaDescriptionCompat mediaDescriptionCompat2 = this.a1;
        Uri iconUri = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getIconUri() : null;
        cb8 cb8Var = this.b1;
        Bitmap bitmap = cb8Var == null ? this.c1 : cb8Var.a;
        Uri uri = cb8Var == null ? this.d1 : cb8Var.b;
        if (bitmap != iconBitmap || (bitmap == null && !Objects.equals(uri, iconUri))) {
            cb8 cb8Var2 = this.b1;
            if (cb8Var2 != null) {
                cb8Var2.cancel(true);
            }
            cb8 cb8Var3 = new cb8(this);
            this.b1 = cb8Var3;
            cb8Var3.execute(new Void[0]);
        }
    }

    public final void i() {
        MediaControllerCompat mediaControllerCompat = this.Y0;
        db8 db8Var = this.Z0;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.unregisterCallback(db8Var);
            this.Y0 = null;
        }
    }

    public final void j(qb8 qb8Var) {
        if (qb8Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.w0.equals(qb8Var)) {
            return;
        }
        this.w0 = qb8Var;
        if (this.E0) {
            yb8 yb8Var = this.Y;
            ga8 ga8Var = this.Z;
            yb8Var.f(ga8Var);
            yb8Var.a(qb8Var, ga8Var, 1);
            m();
        }
    }

    public final void k() {
        Context context = this.C0;
        getWindow().setLayout(!context.getResources().getBoolean(zlb.is_tablet) ? -1 : pfa.p(context), context.getResources().getBoolean(zlb.is_tablet) ? -2 : -1);
        this.c1 = null;
        this.d1 = null;
        h();
        l();
        n();
    }

    public final void l() {
        Bitmap bitmap;
        if ((this.L0 != null || this.N0) ? true : !this.D0) {
            this.P0 = true;
            return;
        }
        this.P0 = false;
        if (!this.x0.g() || this.x0.d()) {
            dismiss();
        }
        if (!this.e1 || (((bitmap = this.f1) != null && bitmap.isRecycled()) || this.f1 == null)) {
            Bitmap bitmap2 = this.f1;
            if (bitmap2 != null && bitmap2.isRecycled()) {
                Objects.toString(this.f1);
            }
            this.U0.setVisibility(8);
            this.T0.setVisibility(8);
            this.S0.setImageBitmap(null);
        } else {
            this.U0.setVisibility(0);
            this.U0.setImageBitmap(this.f1);
            this.U0.setBackgroundColor(this.g1);
            this.T0.setVisibility(0);
            Bitmap bitmap3 = this.f1;
            RenderScript renderScriptCreate = RenderScript.create(this.C0);
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap3);
            Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            scriptIntrinsicBlurCreate.setRadius(10.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
            Bitmap bitmapCopy = bitmap3.copy(bitmap3.getConfig(), true);
            allocationCreateTyped.copyTo(bitmapCopy);
            allocationCreateFromBitmap.destroy();
            allocationCreateTyped.destroy();
            scriptIntrinsicBlurCreate.destroy();
            renderScriptCreate.destroy();
            this.S0.setImageBitmap(bitmapCopy);
        }
        this.e1 = false;
        this.f1 = null;
        this.g1 = 0;
        MediaDescriptionCompat mediaDescriptionCompat = this.a1;
        CharSequence title = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.getTitle();
        boolean z = !TextUtils.isEmpty(title);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.a1;
        CharSequence subtitle = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.getSubtitle() : null;
        boolean zIsEmpty = true ^ TextUtils.isEmpty(subtitle);
        if (z) {
            this.V0.setText(title);
        } else {
            this.V0.setText(this.X0);
        }
        if (!zIsEmpty) {
            this.W0.setVisibility(8);
        } else {
            this.W0.setText(subtitle);
            this.W0.setVisibility(0);
        }
    }

    public final void m() {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        ArrayList arrayList2 = this.z0;
        arrayList2.clear();
        ArrayList arrayList3 = this.A0;
        arrayList3.clear();
        arrayList.addAll(Collections.unmodifiableList(this.x0.u));
        wb8 wb8Var = this.x0.a;
        wb8Var.getClass();
        yb8.b();
        for (xb8 xb8Var : Collections.unmodifiableList(wb8Var.b)) {
            x3a x3aVarB = this.x0.b(xb8Var);
            if (x3aVarB != null) {
                if (x3aVarB.A()) {
                    arrayList2.add(xb8Var);
                }
                lb8 lb8Var = (lb8) x3aVarB.b;
                if (lb8Var != null && lb8Var.e) {
                    arrayList3.add(xb8Var);
                }
            }
        }
        g(arrayList2);
        g(arrayList3);
        zo4 zo4Var = zo4.X;
        Collections.sort(arrayList, zo4Var);
        Collections.sort(arrayList2, zo4Var);
        Collections.sort(arrayList3, zo4Var);
        this.I0.F();
    }

    public final void n() {
        if (this.E0) {
            if (SystemClock.uptimeMillis() - this.F0 < 300) {
                fx fxVar = this.G0;
                fxVar.removeMessages(1);
                fxVar.sendEmptyMessageAtTime(1, this.F0 + 300);
                return;
            }
            if ((this.L0 != null || this.N0) ? true : !this.D0) {
                this.O0 = true;
                return;
            }
            this.O0 = false;
            if (!this.x0.g() || this.x0.d()) {
                dismiss();
            }
            this.F0 = SystemClock.uptimeMillis();
            this.I0.E();
        }
    }

    public final void o() {
        if (this.O0) {
            n();
        }
        if (this.P0) {
            l();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E0 = true;
        this.Y.a(this.w0, this.Z, 1);
        m();
        boolean z = yb8.c;
        i();
    }

    @Override // defpackage.fn, defpackage.g83, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i = 1;
        int i2 = 0;
        super.onCreate(bundle);
        setContentView(trb.mr_cast_dialog);
        Context context = this.C0;
        int i3 = fc8.a;
        getWindow().getDecorView().setBackgroundColor(hq3.a(context, fc8.i(context) ? gmb.mr_dynamic_dialog_background_light : gmb.mr_dynamic_dialog_background_dark));
        ImageButton imageButton = (ImageButton) findViewById(gob.mr_cast_close_button);
        this.Q0 = imageButton;
        imageButton.setColorFilter(-1);
        this.Q0.setOnClickListener(new bb8(this, i2));
        Button button = (Button) findViewById(gob.mr_cast_stop_button);
        this.R0 = button;
        button.setTextColor(-1);
        this.R0.setOnClickListener(new bb8(this, i));
        this.I0 = new hb8(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(gob.mr_cast_list);
        this.H0 = recyclerView;
        recyclerView.setAdapter(this.I0);
        this.H0.setLayoutManager(new LinearLayoutManager());
        this.J0 = new ib8(this, i2);
        this.K0 = new HashMap();
        this.M0 = new HashMap();
        this.S0 = (ImageView) findViewById(gob.mr_cast_meta_background);
        this.T0 = findViewById(gob.mr_cast_meta_black_scrim);
        this.U0 = (ImageView) findViewById(gob.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(gob.mr_cast_meta_title);
        this.V0 = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(gob.mr_cast_meta_subtitle);
        this.W0 = textView2;
        textView2.setTextColor(-1);
        this.X0 = context.getResources().getString(nub.mr_cast_dialog_title_view_placeholder);
        this.D0 = true;
        k();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E0 = false;
        this.Y.f(this.Z);
        this.G0.removeCallbacksAndMessages(null);
        i();
    }
}
