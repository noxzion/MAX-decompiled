package ru.ok.tamtam.android.widgets.quickcamera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.gkb;
import defpackage.ju1;
import defpackage.os1;
import defpackage.s7f;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class LibraryCameraApiView extends FrameLayout implements os1 {
    public LibraryCameraApiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        View view = new View(context);
        view.setKeepScreenOn(true);
        addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // defpackage.os1
    public final void a(File file) {
    }

    @Override // defpackage.os1
    public final void b() {
    }

    @Override // defpackage.os1
    public final void c() {
    }

    @Override // defpackage.os1
    public final void d(ExecutorService executorService) {
    }

    @Override // defpackage.os1
    public final void e() {
    }

    @Override // defpackage.os1
    public final void f(boolean z) {
    }

    @Override // defpackage.os1
    public final void g() {
    }

    @Override // android.view.View, defpackage.os1
    public View getRootView() {
        return this;
    }

    @Override // defpackage.os1
    public final void h() {
    }

    @Override // defpackage.os1
    public final void i() {
    }

    @Override // defpackage.os1
    public final boolean j() {
        return false;
    }

    @Override // defpackage.os1
    public void setCameraListener(ju1 ju1Var) {
    }

    @Override // defpackage.os1
    public void setFlash(String str) {
    }

    public void setPictureSize(gkb gkbVar) {
    }

    public void setVideoQuality(s7f s7fVar) {
    }
}
