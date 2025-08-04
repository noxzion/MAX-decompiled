package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import ru.ok.messages.media.mediabar.NumericCheckButton;

/* loaded from: classes2.dex */
public final class ze9 extends v2 implements xhe {
    public ImageView A0;
    public ImageView B0;
    public ImageView C0;
    public NumericCheckButton D0;
    public FrameLayout E0;
    public ImageView F0;
    public View G0;
    public final zg4 X;
    public ViewGroup Y;
    public FrameLayout Z;
    public final tg o;
    public AppCompatTextView w0;
    public ProgressBar x0;
    public AppCompatImageButton y0;
    public AppCompatImageButton z0;

    public ze9(Context context, ViewStub viewStub, tg tgVar) throws Resources.NotFoundException {
        super(context);
        this.o = tgVar;
        this.X = zg4.b();
        viewStub.setLayoutResource(zrb.cl_local_media_toolbox);
        this.c = viewStub.inflate();
        n();
    }

    public static void D(ImageView imageView, boolean z, wce wceVar) {
        if (z) {
            imageView.setBackground(swb.H(Integer.valueOf(wceVar.k), null, null));
            imageView.setColorFilter(wceVar.l);
        } else {
            imageView.setBackground(wceVar.a());
            imageView.setColorFilter(wceVar.w);
        }
    }

    public final void A(ol7 ol7Var) {
        B(this.w0, ol7Var.b);
        B(this.x0, ol7Var.c);
        FrameLayout frameLayout = this.Z;
        float f = ol7Var.a ? 1.0f : 0.35f;
        boolean z = ol7Var.X;
        C(frameLayout, z, f);
        FrameLayout frameLayout2 = this.E0;
        boolean z2 = ol7Var.o;
        B(frameLayout2, z2);
        B(this.F0, !z2);
        B(this.y0, z);
        boolean z3 = z && ol7Var.F0;
        B(this.z0, z3);
        if (z3) {
            this.z0.setSelected(ol7Var.E0);
        }
        B(this.A0, ol7Var.Z);
        B(this.B0, ol7Var.x0);
        B(this.C0, ol7Var.w0);
        this.w0.setText(ol7Var.y0.a);
        if (ol7Var.z0) {
            this.D0.setEnabled(true);
            this.D0.setNumber(ol7Var.A0);
            a24.Z(this.E0, 300L, new ue9(this, 1));
        } else {
            a24.Z(this.E0, 300L, new b20(6));
            this.D0.setNumber(0);
            this.D0.setEnabled(false);
        }
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E((Context) this.b);
        D(this.A0, ol7Var.B0, wceVarE);
        D(this.C0, ol7Var.C0, wceVarE);
        D(this.B0, ol7Var.D0, wceVarE);
    }

    public final void B(View view, boolean z) {
        C(view, z, 1.0f);
    }

    public final void C(View view, boolean z, float f) {
        zbf zbfVarA = eaf.a(view);
        we9 we9Var = new we9(0, view, z);
        WeakReference weakReference = zbfVarA.a;
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.animate().withStartAction(we9Var);
        }
        if (!z) {
            f = 0.0f;
        }
        zbfVarA.a(f);
        we9 we9Var2 = new we9(1, view, z);
        View view3 = (View) weakReference.get();
        if (view3 != null) {
            view3.animate().withEndAction(we9Var2);
        }
        zbfVarA.c(this.o.a.b());
        View view4 = (View) weakReference.get();
        if (view4 != null) {
            view4.animate().start();
        }
    }

    @Override // defpackage.xhe
    public final void c() {
        if (((View) this.c) == null) {
            return;
        }
        r7e r7eVar = wce.a0;
        Context context = (Context) this.b;
        wce wceVarE = fja.E(context);
        this.Y.setBackgroundColor(wceVarE.m);
        this.G0.setBackgroundColor(wceVarE.K);
        AppCompatImageButton appCompatImageButton = this.y0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i = wceVarE.w;
        appCompatImageButton.setColorFilter(i, mode);
        this.y0.setBackground(wceVarE.a());
        this.z0.setColorFilter(i, mode);
        this.z0.setBackground(wceVarE.a());
        this.w0.setTextColor(i);
        Integer numValueOf = Integer.valueOf(i);
        zg4 zg4Var = this.X;
        this.Z.setBackground(swb.L(0, numValueOf, Integer.valueOf(zg4Var.b), zg4Var.d));
        um4.g(this.x0.getIndeterminateDrawable(), i);
        um4.g(this.A0.getDrawable(), i);
        um4.g(this.B0.getDrawable(), i);
        um4.g(this.C0.getDrawable(), i);
        this.A0.setBackground(wceVarE.a());
        this.B0.setBackground(wceVarE.a());
        this.C0.setBackground(wceVarE.a());
        um4.g(this.F0.getDrawable(), wceVarE.k);
        this.F0.setBackground(wceVarE.a());
        Drawable drawableMutate = gq3.b(context, zhc.n).mutate();
        um4.g(drawableMutate, i);
        this.D0.setUncheckedBackground(drawableMutate);
    }

    @Override // defpackage.v2
    public final void n() throws Resources.NotFoundException {
        this.Y = (ViewGroup) ((View) this.c).findViewById(yqb.local_media_toolbox__content);
        FrameLayout frameLayout = (FrameLayout) ((View) this.c).findViewById(yqb.local_media_toolbox__quality_container);
        this.Z = frameLayout;
        final int i = 0;
        frameLayout.setOnClickListener(new ue9(this, 0));
        this.w0 = (AppCompatTextView) ((View) this.c).findViewById(yqb.local_media_toolbox__quality_text);
        this.x0 = (ProgressBar) ((View) this.c).findViewById(yqb.local_media_toolbox__quality_progress);
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ((View) this.c).findViewById(yqb.local_media_toolbox__trim_btn);
        this.y0 = appCompatImageButton;
        at7.i(appCompatImageButton, new j6(this) { // from class: ye9
            public final /* synthetic */ ze9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i) {
                    case 0:
                        this.b.o(new xe9(2));
                        break;
                    case 1:
                        this.b.o(new xe9(4));
                        break;
                    case 2:
                        this.b.o(new xe9(1));
                        break;
                    case 3:
                        this.b.o(new xe9(3));
                        break;
                    case 4:
                        this.b.o(new xe9(0));
                        break;
                    default:
                        this.b.o(new ai0(28));
                        break;
                }
            }
        });
        AppCompatImageButton appCompatImageButton2 = (AppCompatImageButton) ((View) this.c).findViewById(yqb.local_media_toolbox__mute_btn);
        this.z0 = appCompatImageButton2;
        Drawable drawable = ((View) this.c).getResources().getDrawable(zhc.j0);
        Drawable drawable2 = ((View) this.c).getResources().getDrawable(zhc.h0);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        appCompatImageButton2.setImageDrawable(stateListDrawable);
        final int i2 = 1;
        at7.i(this.z0, new j6(this) { // from class: ye9
            public final /* synthetic */ ze9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.o(new xe9(2));
                        break;
                    case 1:
                        this.b.o(new xe9(4));
                        break;
                    case 2:
                        this.b.o(new xe9(1));
                        break;
                    case 3:
                        this.b.o(new xe9(3));
                        break;
                    case 4:
                        this.b.o(new xe9(0));
                        break;
                    default:
                        this.b.o(new ai0(28));
                        break;
                }
            }
        });
        this.A0 = (ImageView) ((View) this.c).findViewById(yqb.local_media_toolbox__photo_crop_btn);
        this.B0 = (ImageView) ((View) this.c).findViewById(yqb.local_media_toolbox__photo_edit_btn);
        this.C0 = (ImageView) ((View) this.c).findViewById(yqb.local_media_toolbox__photo_filter_btn);
        final int i3 = 2;
        at7.i(this.A0, new j6(this) { // from class: ye9
            public final /* synthetic */ ze9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i3) {
                    case 0:
                        this.b.o(new xe9(2));
                        break;
                    case 1:
                        this.b.o(new xe9(4));
                        break;
                    case 2:
                        this.b.o(new xe9(1));
                        break;
                    case 3:
                        this.b.o(new xe9(3));
                        break;
                    case 4:
                        this.b.o(new xe9(0));
                        break;
                    default:
                        this.b.o(new ai0(28));
                        break;
                }
            }
        });
        final int i4 = 3;
        at7.i(this.B0, new j6(this) { // from class: ye9
            public final /* synthetic */ ze9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i4) {
                    case 0:
                        this.b.o(new xe9(2));
                        break;
                    case 1:
                        this.b.o(new xe9(4));
                        break;
                    case 2:
                        this.b.o(new xe9(1));
                        break;
                    case 3:
                        this.b.o(new xe9(3));
                        break;
                    case 4:
                        this.b.o(new xe9(0));
                        break;
                    default:
                        this.b.o(new ai0(28));
                        break;
                }
            }
        });
        final int i5 = 4;
        at7.i(this.C0, new j6(this) { // from class: ye9
            public final /* synthetic */ ze9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i5) {
                    case 0:
                        this.b.o(new xe9(2));
                        break;
                    case 1:
                        this.b.o(new xe9(4));
                        break;
                    case 2:
                        this.b.o(new xe9(1));
                        break;
                    case 3:
                        this.b.o(new xe9(3));
                        break;
                    case 4:
                        this.b.o(new xe9(0));
                        break;
                    default:
                        this.b.o(new ai0(28));
                        break;
                }
            }
        });
        this.D0 = (NumericCheckButton) ((View) this.c).findViewById(yqb.local_media_toolbox__btn_select);
        this.E0 = (FrameLayout) ((View) this.c).findViewById(yqb.local_media_toolbox__fl_select);
        ImageView imageView = (ImageView) ((View) this.c).findViewById(yqb.local_media_toolbox__btn_apply);
        this.F0 = imageView;
        final int i6 = 5;
        at7.i(imageView, new j6(this) { // from class: ye9
            public final /* synthetic */ ze9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i6) {
                    case 0:
                        this.b.o(new xe9(2));
                        break;
                    case 1:
                        this.b.o(new xe9(4));
                        break;
                    case 2:
                        this.b.o(new xe9(1));
                        break;
                    case 3:
                        this.b.o(new xe9(3));
                        break;
                    case 4:
                        this.b.o(new xe9(0));
                        break;
                    default:
                        this.b.o(new ai0(28));
                        break;
                }
            }
        });
        this.G0 = ((View) this.c).findViewById(yqb.local_media_toolbox__separator_bottom);
        c();
        ViewGroup viewGroup = this.Y;
        ss8 ss8Var = new ss8(8, this);
        WeakHashMap weakHashMap = eaf.a;
        t9f.u(viewGroup, ss8Var);
        r9f.c(this.Y);
    }
}
