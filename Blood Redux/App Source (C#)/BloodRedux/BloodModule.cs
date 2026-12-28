// ByteLab .NET CIL -> C# Decompiler
// Assembly   : BloodRedux (0.0.0.0)
// CLR        : v4.0.30319 • x86 (32-bit / AnyCPU)
// Provenance : Reconstructed from .NET #~ metadata & CIL bytecode

using System;
using System.Collections.Generic;

namespace BloodRedux
{
    public class BloodModule : Module
    {
        public override string get_Name()
        {
            return "BloodRedux";
        }

        public override string get_Author()
        {
            return "kamonkus";
        }

        public override Version get_Version()
        {
            return new Version(0);
        }

        public override ConsoleColor get_Color()
        {
            return 12;
        }

        protected override void OnModuleRegistered()
        {
            tok_0x2b00000b();
            return;
        }

        protected override void OnModuleUnregistered()
        {
            return;
        }

        public BloodModule()
        {
            Module(this);
            return;
        }

    }
}
