#pragma once

#include <ostream>
#include <string>
#include <vector>

#include "bytecode.h"
#include "opcodes.h"

namespace luaudec {

std::string quoteString(const std::string& s);
std::string formatNumber(double d);
std::vector<uint32_t> decodeImport(uint32_t id);
std::string constantToString(const Bytecode& bc, const Proto& p, uint32_t idx);
std::string constantName(const Bytecode& bc, const Proto& p, uint32_t idx);
void disassembleProto(const Bytecode& bc, const Proto& p, std::ostream& out);

}  // namespace luaudec
