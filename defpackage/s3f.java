package defpackage;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes.dex */
public final class s3f implements q3f {
    public final q3f a;
    public final Range b;
    public final Range c;
    public final HashSet o;

    public s3f(q3f q3fVar) {
        HashSet hashSet = new HashSet();
        this.o = hashSet;
        this.a = q3fVar;
        int iA1 = q3fVar.a1();
        this.b = Range.create(Integer.valueOf(iA1), Integer.valueOf(((int) Math.ceil(4096.0d / iA1)) * iA1));
        int iW1 = q3fVar.w1();
        this.c = Range.create(Integer.valueOf(iW1), Integer.valueOf(((int) Math.ceil(2160.0d / iW1)) * iW1));
        List list = MediaCodecInfoReportIncorrectInfoQuirk.a;
        hashSet.addAll(MediaCodecInfoReportIncorrectInfoQuirk.a.contains(Build.MODEL.toLowerCase(Locale.US)) ? Collections.singleton(new Size(1920, 1080)) : Collections.emptySet());
    }

    public static q3f a(q3f q3fVar, Size size) {
        if (!(q3fVar instanceof s3f)) {
            if (xf4.a.j(MediaCodecInfoReportIncorrectInfoQuirk.class) != null) {
                q3fVar = new s3f(q3fVar);
            } else if (size != null && !q3fVar.Q0(size.getWidth(), size.getHeight())) {
                Range rangeX1 = q3fVar.x1();
                Range rangeE1 = q3fVar.E1();
                size.toString();
                Objects.toString(rangeX1);
                Objects.toString(rangeE1);
                q3fVar = new s3f(q3fVar);
            }
        }
        if (size != null && (q3fVar instanceof s3f)) {
            ((s3f) q3fVar).o.add(size);
        }
        return q3fVar;
    }

    @Override // defpackage.q3f
    public final boolean A1(int i, int i2) {
        q3f q3fVar = this.a;
        if (q3fVar.A1(i, i2)) {
            return true;
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (size.getWidth() == i && size.getHeight() == i2) {
                return true;
            }
        }
        if (this.b.contains((Range) Integer.valueOf(i))) {
            if (this.c.contains((Range) Integer.valueOf(i2)) && i % q3fVar.a1() == 0 && i2 % q3fVar.w1() == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.q3f
    public final Range E1() {
        return this.c;
    }

    @Override // defpackage.q3f
    public final int a1() {
        return this.a.a1();
    }

    @Override // defpackage.q3f
    public final Range b1() {
        return this.a.b1();
    }

    @Override // defpackage.q3f
    public final boolean h1() {
        return this.a.h1();
    }

    @Override // defpackage.q3f
    public final Range r1(int i) {
        Integer numValueOf = Integer.valueOf(i);
        Range range = this.c;
        boolean zContains = range.contains((Range) numValueOf);
        q3f q3fVar = this.a;
        e07.j("Not supported height: " + i + " which is not in " + range + " or can not be divided by alignment " + q3fVar.w1(), zContains && i % q3fVar.w1() == 0);
        return this.b;
    }

    @Override // defpackage.q3f
    public final Range v1(int i) {
        Integer numValueOf = Integer.valueOf(i);
        Range range = this.b;
        boolean zContains = range.contains((Range) numValueOf);
        q3f q3fVar = this.a;
        e07.j("Not supported width: " + i + " which is not in " + range + " or can not be divided by alignment " + q3fVar.a1(), zContains && i % q3fVar.a1() == 0);
        return this.c;
    }

    @Override // defpackage.q3f
    public final int w1() {
        return this.a.w1();
    }

    @Override // defpackage.q3f
    public final Range x1() {
        return this.b;
    }
}
