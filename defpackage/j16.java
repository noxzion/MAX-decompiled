package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import java.io.IOException;
import one.me.image.crop.view.ImageCropView;
import ru.ok.messages.media.crop.FrgTamCropImage;

/* loaded from: classes2.dex */
public final /* synthetic */ class j16 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrgTamCropImage b;

    public /* synthetic */ j16(FrgTamCropImage frgTamCropImage, int i) {
        this.a = i;
        this.b = frgTamCropImage;
    }

    @Override // defpackage.j6
    public final void run() throws IOException {
        switch (this.a) {
            case 0:
                FrgTamCropImage frgTamCropImage = this.b;
                ((o2a) ((k93) frgTamCropImage.t1.b)).b().f("LOCAL_MEDIA_ROTATE");
                j76 j76Var = frgTamCropImage.F1.a;
                Matrix matrix = j76Var.H0;
                matrix.reset();
                float currentScale = 1.0f / j76Var.getCurrentScale();
                matrix.postScale(currentScale, currentScale);
                RectF rectF = j76Var.I0;
                rectF.set(j76Var.G0);
                matrix.mapRect(rectF);
                float fWidth = rectF.width();
                j76 j76Var2 = frgTamCropImage.F1.a;
                RectF rectF2 = j76Var2.G0;
                float fCenterX = rectF2.centerX();
                float fCenterY = rectF2.centerY();
                Matrix matrix2 = j76Var2.y0;
                matrix2.postRotate(90.0f, fCenterX, fCenterY);
                j76Var2.setImageMatrix(matrix2);
                rha rhaVar = frgTamCropImage.F1.b;
                float f = 1.0f / rhaVar.x0;
                rhaVar.x0 = f;
                RectF rectF3 = rhaVar.a;
                rhaVar.a(rectF3, f);
                rhaVar.b();
                sha shaVar = rhaVar.Q0;
                if (shaVar != null) {
                    ((ImageCropView) shaVar).a.setCropRect(rectF3);
                }
                rhaVar.postInvalidateOnAnimation();
                j76 j76Var3 = frgTamCropImage.F1.a;
                Matrix matrix3 = j76Var3.H0;
                matrix3.reset();
                float currentScale2 = 1.0f / j76Var3.getCurrentScale();
                matrix3.postScale(currentScale2, currentScale2);
                RectF rectF4 = j76Var3.I0;
                rectF4.set(j76Var3.G0);
                matrix3.mapRect(rectF4);
                float fHeight = rectF4.height() / fWidth;
                j76 j76Var4 = frgTamCropImage.F1.a;
                RectF rectF5 = j76Var4.G0;
                float fCenterX2 = rectF5.centerX();
                float fCenterY2 = rectF5.centerY();
                if (fHeight != 0.0f) {
                    Matrix matrix4 = j76Var4.y0;
                    matrix4.postScale(fHeight, fHeight, fCenterX2, fCenterY2);
                    j76Var4.setImageMatrix(matrix4);
                }
                frgTamCropImage.F1.a();
                break;
            case 1:
                FrgTamCropImage frgTamCropImage2 = this.b;
                ((o2a) ((k93) frgTamCropImage2.t1.b)).b().f("LOCAL_MEDIA_FLIP");
                j76 j76Var5 = frgTamCropImage2.F1.a;
                RectF rectF6 = j76Var5.G0;
                float fCenterX3 = rectF6.centerX();
                float fCenterY3 = rectF6.centerY();
                Matrix matrix5 = j76Var5.y0;
                matrix5.postScale(-1.0f, 1.0f, fCenterX3, fCenterY3);
                j76Var5.setImageMatrix(matrix5);
                frgTamCropImage2.F1.a();
                break;
            case 2:
                j76 j76Var6 = this.b.F1.a;
                j76Var6.J0 = 0.0f;
                j76Var6.f();
                break;
            case 3:
                this.b.f1();
                break;
            case 4:
                FrgTamCropImage frgTamCropImage3 = this.b;
                frgTamCropImage3.getClass();
                new y63(1, new j16(frgTamCropImage3, 5)).k(cnc.a()).h(de.a()).i(new pn1(new k16(frgTamCropImage3, 1), 0, new j16(frgTamCropImage3, 6)));
                break;
            case 5:
                FrgTamCropImage frgTamCropImage4 = this.b;
                ImageCropView imageCropView = frgTamCropImage4.F1;
                Bitmap.CompressFormat compressFormat = frgTamCropImage4.Z.getBoolean("ru.ok.tamtam.extra.SAVE_AS_PNG") ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
                j76 j76Var7 = imageCropView.a;
                j76Var7.i(j76Var7.getViewBitmap(), j76Var7.getImageOutputPath(), compressFormat);
                break;
            case 6:
                FrgTamCropImage frgTamCropImage5 = this.b;
                r5 r5VarH1 = frgTamCropImage5.h1();
                if (r5VarH1 != null) {
                    Uri uri = (Uri) frgTamCropImage5.Z.getParcelable("ru.ok.tamtam.extra.ADDITIONAL_SOURCE_URI");
                    Uri uri2 = (Uri) frgTamCropImage5.Z.getParcelable("ru.ok.tamtam.extra.ADDITIONAL_RESULT_URI");
                    if (uri != null && uri2 != null) {
                        int maxBitmapSize = frgTamCropImage5.F1.getMaxBitmapSize();
                        new vm0(r5VarH1, (Uri) frgTamCropImage5.Z.getParcelable("ru.ok.tamtam.extra.ADDITIONAL_SOURCE_URI"), null, maxBitmapSize, maxBitmapSize, new u5g(13, frgTamCropImage5)).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                        break;
                    } else {
                        frgTamCropImage5.t1();
                        break;
                    }
                }
                break;
            default:
                this.b.t1();
                break;
        }
    }
}
