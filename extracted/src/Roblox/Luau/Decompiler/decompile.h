#pragma once

#include <string>

#include "bytecode.h"

namespace luaudec {

// Reconstructs Luau source for `protoIndex` and every proto reachable from it.
std::string decompile(const Bytecode& bc, uint32_t protoIndex);

// One-call entry point for embedding: parses a serialized chunk, recovers the
// opcode mapping if the producer encoded it, and decompiles the main proto.
//
// Never throws -- on malformed input it returns a source file whose first line
// is a `--` comment describing the failure, so a caller can hand the result
// straight to the user without a second error path.  Thread-safe: no global
// state beyond an internal cache of the last recovered opcode mapping.
std::string decompileBlob(const void* data, size_t size);

}  // namespace luaudec
