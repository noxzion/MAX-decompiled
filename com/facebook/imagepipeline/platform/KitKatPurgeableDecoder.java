package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import defpackage.e13;
import defpackage.ez3;
import defpackage.jl8;
import defpackage.lj4;
import defpackage.t54;
import defpackage.zi5;

@lj4
@TargetApi(19)
/* loaded from: classes.dex */
public class KitKatPurgeableDecoder extends DalvikPurgeableDecoder {
    public final zi5 c;

    @lj4
    public KitKatPurgeableDecoder(zi5 zi5Var) {
        this.c = zi5Var;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap b(e13 e13Var, BitmapFactory.Options options) {
        jl8 jl8Var = (jl8) e13Var.e0();
        int iU = jl8Var.U();
        t54 t54VarA = this.c.a(iU);
        try {
            byte[] bArr = (byte[]) t54VarA.e0();
            jl8Var.S(0, 0, iU, bArr);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iU, options);
            ez3.n(bitmapDecodeByteArray, "BitmapFactory returned null");
            return bitmapDecodeByteArray;
        } finally {
            e13.S(t54VarA);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap c(e13 e13Var, int i, BitmapFactory.Options options) {
        byte[] bArr = DalvikPurgeableDecoder.d(i, e13Var) ? null : DalvikPurgeableDecoder.b;
        jl8 jl8Var = (jl8) e13Var.e0();
        if (!(i <= jl8Var.U())) {
            throw new IllegalArgumentException();
        }
        int i2 = i + 2;
        t54 t54VarA = this.c.a(i2);
        try {
            byte[] bArr2 = (byte[]) t54VarA.e0();
            jl8Var.S(0, 0, i, bArr2);
            if (bArr != null) {
                bArr2[i] = -1;
                bArr2[i + 1] = -39;
                i = i2;
            }
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr2, 0, i, options);
            ez3.n(bitmapDecodeByteArray, "BitmapFactory returned null");
            return bitmapDecodeByteArray;
        } finally {
            e13.S(t54VarA);
        }
    }
}
