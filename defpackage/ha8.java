package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.SparseArray;

/* loaded from: classes.dex */
public final class ha8 extends AsyncTask {
    public final int a;
    public final Context b;
    public final /* synthetic */ ia8 c;

    public ha8(ia8 ia8Var, int i, Context context) {
        this.c = ia8Var;
        this.a = i;
        this.b = context;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        SparseArray sparseArray = ia8.J0;
        int i = this.a;
        if (((Drawable.ConstantState) sparseArray.get(i)) == null) {
            return am7.n(this.b, i);
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        Drawable drawable = (Drawable) obj;
        if (drawable != null) {
            ia8.J0.put(this.a, drawable.getConstantState());
        }
        this.c.y0 = null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Drawable drawableNewDrawable = (Drawable) obj;
        int i = this.a;
        ia8 ia8Var = this.c;
        if (drawableNewDrawable != null) {
            ia8.J0.put(i, drawableNewDrawable.getConstantState());
            ia8Var.y0 = null;
        } else {
            Drawable.ConstantState constantState = (Drawable.ConstantState) ia8.J0.get(i);
            if (constantState != null) {
                drawableNewDrawable = constantState.newDrawable();
            }
            ia8Var.y0 = null;
        }
        ia8Var.setRemoteIndicatorDrawableInternal(drawableNewDrawable);
    }
}
