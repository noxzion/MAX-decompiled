package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class g1f {
    public final yr a;
    public final yr b;
    public final yr c;

    public g1f(yr yrVar, yr yrVar2, yr yrVar3) {
        this.a = yrVar;
        this.b = yrVar2;
        this.c = yrVar3;
    }

    public abstract h1f a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        yr yrVar = this.c;
        Class cls2 = (Class) yrVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        yrVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException, SecurityException {
        yr yrVar = this.a;
        Method method = (Method) yrVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, g1f.class.getClassLoader()).getDeclaredMethod("read", g1f.class);
        yrVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String name = cls.getName();
        yr yrVar = this.b;
        Method method = (Method) yrVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, g1f.class);
        yrVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((h1f) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((h1f) this).e.readParcelable(h1f.class.getClassLoader());
    }

    public final i1f h() {
        String string = ((h1f) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (i1f) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((h1f) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((h1f) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(i1f i1fVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (i1fVar == null) {
            ((h1f) this).e.writeString(null);
            return;
        }
        try {
            ((h1f) this).e.writeString(b(i1fVar.getClass()).getName());
            h1f h1fVarA = a();
            try {
                d(i1fVar.getClass()).invoke(null, i1fVar, h1fVarA);
                int i = h1fVarA.i;
                if (i >= 0) {
                    int i2 = h1fVarA.d.get(i);
                    Parcel parcel = h1fVarA.e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(i1fVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
